package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BagPreferences
import com.example.data.CatalogData
import com.example.data.ProductPrices
import com.example.model.BagEntry
import com.example.model.BoutiqueTab
import com.example.model.Product
import com.example.model.ProductCategory
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SorellaUiState(
    val currentTab: BoutiqueTab = BoutiqueTab.HOME,
    val selectedCategory: ProductCategory = ProductCategory.ALL,
    val searchQuery: String = "",
    val isSearchActive: Boolean = false,
    val showSavedOnly: Boolean = false,
    val selectedProduct: Product? = null,
    val isBagOpen: Boolean = false,
    val bagEntries: List<BagEntry> = emptyList(),
    val wishlistIds: Set<String> = emptySet(),
    val newsletterSubscribedEmail: String = "",
    val contactSubmitted: Boolean = false
) {
    /** Filters out any stale persisted IDs from removed mockup products. */
    val validBagEntries: List<BagEntry>
        get() = bagEntries.filter { CatalogData.getProductById(it.productId) != null }

    val validWishlistIds: Set<String>
        get() = wishlistIds.filterTo(mutableSetOf()) { CatalogData.getProductById(it) != null }

    val totalBagCount: Int get() = validBagEntries.sumOf { it.quantity }

    val bagSubtotalKsh: Int
        get() = validBagEntries.sumOf { entry ->
            val price = CatalogData.getProductById(entry.productId)?.priceKsh ?: 0
            price * entry.quantity
        }

    val hasPlaceholderItemsInBag: Boolean
        get() = validBagEntries.any { entry ->
            CatalogData.getProductById(entry.productId)?.hasPlaceholderPrice == true
        }

    val deliveryFeeLabel: String
        get() = if (bagSubtotalKsh >= ProductPrices.FREE_DELIVERY_THRESHOLD_KSH && bagSubtotalKsh > 0) {
            "Complimentary"
        } else {
            ProductPrices.STANDARD_DELIVERY_FEE_KSH
        }

    val estimatedTotalKsh: Int get() = bagSubtotalKsh

    val filteredProducts: List<Product>
        get() = CatalogData.products.filter { product ->
            val matchesCategory = selectedCategory == ProductCategory.ALL ||
                product.category == selectedCategory
            val matchesSaved = !showSavedOnly || product.id in validWishlistIds
            val query = searchQuery.trim().lowercase()
            val matchesQuery = query.isEmpty() ||
                product.name.lowercase().contains(query) ||
                product.subtitle.lowercase().contains(query) ||
                product.colorName.lowercase().contains(query) ||
                product.description.lowercase().contains(query) ||
                product.category.label.lowercase().contains(query)
            matchesCategory && matchesSaved && matchesQuery
        }
}

class SorellaViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = BagPreferences(application.applicationContext)

    private val _uiState = MutableStateFlow(SorellaUiState())
    val uiState: StateFlow<SorellaUiState> = _uiState.asStateFlow()

    private val _snackbarEvents = MutableSharedFlow<String>()
    val snackbarEvents: SharedFlow<String> = _snackbarEvents.asSharedFlow()

    init {
        viewModelScope.launch {
            combine(
                preferences.bagEntriesFlow,
                preferences.wishlistIdsFlow,
                preferences.newsletterEmailFlow
            ) { bag, wishlist, email ->
                Triple(bag, wishlist, email)
            }.collect { (bag, wishlist, email) ->
                _uiState.update { state ->
                    state.copy(
                        bagEntries = bag,
                        wishlistIds = wishlist,
                        newsletterSubscribedEmail = email
                    )
                }
            }
        }
    }

    fun selectTab(tab: BoutiqueTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun openShopWithCategory(category: ProductCategory, searchFilter: String = "") {
        val safeCategory = if (category in CatalogData.activeCategories) category else ProductCategory.ALL
        _uiState.update {
            it.copy(
                currentTab = BoutiqueTab.SHOP,
                selectedCategory = safeCategory,
                showSavedOnly = false,
                isSearchActive = searchFilter.isNotBlank(),
                searchQuery = searchFilter
            )
        }
    }

    fun selectCategory(category: ProductCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun toggleSavedOnly() {
        _uiState.update { it.copy(showSavedOnly = !it.showSavedOnly) }
    }

    fun toggleSearchActive() {
        _uiState.update { state ->
            val next = !state.isSearchActive
            state.copy(
                isSearchActive = next,
                searchQuery = if (!next) "" else state.searchQuery
            )
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun openProduct(product: Product) {
        _uiState.update { it.copy(selectedProduct = product) }
    }

    fun closeProduct() {
        _uiState.update { it.copy(selectedProduct = null) }
    }

    fun openBag() {
        _uiState.update { it.copy(isBagOpen = true) }
    }

    fun closeBag() {
        _uiState.update { it.copy(isBagOpen = false) }
    }

    fun addToBag(product: Product, size: String) {
        val current = _uiState.value.validBagEntries.toMutableList()
        val idx = current.indexOfFirst { it.productId == product.id && it.size == size }
        if (idx >= 0) {
            val existing = current[idx]
            current[idx] = existing.copy(quantity = (existing.quantity + 1).coerceAtMost(9))
        } else {
            current.add(BagEntry(productId = product.id, size = size, quantity = 1))
        }
        viewModelScope.launch {
            preferences.saveBag(current)
            _uiState.update { it.copy(selectedProduct = null) }
            _snackbarEvents.emit("${product.name} added to bag")
        }
    }

    fun updateBagQuantity(productId: String, size: String, delta: Int) {
        val current = _uiState.value.validBagEntries.mapNotNull { entry ->
            if (entry.productId == productId && entry.size == size) {
                val updatedQty = entry.quantity + delta
                if (updatedQty <= 0) null else entry.copy(quantity = updatedQty.coerceAtMost(9))
            } else {
                entry
            }
        }
        viewModelScope.launch {
            preferences.saveBag(current)
        }
    }

    fun removeFromBag(productId: String, size: String) {
        val current = _uiState.value.validBagEntries.filterNot {
            it.productId == productId && it.size == size
        }
        viewModelScope.launch {
            preferences.saveBag(current)
            _snackbarEvents.emit("Removed from bag")
        }
    }

    fun clearBag() {
        viewModelScope.launch {
            preferences.saveBag(emptyList())
            _snackbarEvents.emit("Shopping bag cleared")
        }
    }

    fun toggleWishlist(product: Product) {
        val wasSaved = product.id in _uiState.value.validWishlistIds
        viewModelScope.launch {
            preferences.toggleWishlist(product.id)
            _snackbarEvents.emit(
                if (wasSaved) "Removed from saved pieces" else "Saved to your edit"
            )
        }
    }

    fun subscribeNewsletter(email: String) {
        viewModelScope.launch {
            preferences.saveNewsletterEmail(email)
            _snackbarEvents.emit("Welcome to the Sorella Kenya journal")
        }
    }

    fun markContactSubmitted() {
        _uiState.update { it.copy(contactSubmitted = true) }
        viewModelScope.launch {
            _snackbarEvents.emit("Inquiry saved locally for this preview")
        }
    }

    fun resetContactForm() {
        _uiState.update { it.copy(contactSubmitted = false) }
    }
}
