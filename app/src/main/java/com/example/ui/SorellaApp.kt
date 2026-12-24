package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.BoutiqueTab
import com.example.model.ProductCategory
import com.example.ui.components.ProductDetailSheet
import com.example.ui.components.ShoppingBagSheet
import com.example.ui.components.SorellaBottomBar
import com.example.ui.components.SorellaNavigationRail
import com.example.ui.components.SorellaTopBar
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ShopScreen

@Composable
fun SorellaApp(
    viewModel: SorellaViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.snackbarEvents.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    // Back press on secondary tabs returns cleanly to Home
    BackHandler(enabled = uiState.currentTab != BoutiqueTab.HOME) {
        viewModel.selectTab(BoutiqueTab.HOME)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 720.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (useRail) {
                SorellaNavigationRail(
                    currentTab = uiState.currentTab,
                    onSelectTab = viewModel::selectTab
                )
            }

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                topBar = {
                    SorellaTopBar(
                        bagCount = uiState.totalBagCount,
                        onLogoClick = { viewModel.selectTab(BoutiqueTab.HOME) },
                        onSearchClick = {
                            if (uiState.currentTab != BoutiqueTab.SHOP) {
                                viewModel.selectTab(BoutiqueTab.SHOP)
                                if (!uiState.isSearchActive) {
                                    viewModel.toggleSearchActive()
                                }
                            } else {
                                viewModel.toggleSearchActive()
                            }
                        },
                        onBagClick = viewModel::openBag
                    )
                },
                bottomBar = {
                    if (!useRail) {
                        SorellaBottomBar(
                            currentTab = uiState.currentTab,
                            onSelectTab = viewModel::selectTab
                        )
                    }
                },
                snackbarHost = {
                    SnackbarHost(hostState = snackbarHostState) { data ->
                        Snackbar(
                            snackbarData = data,
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                },
                modifier = Modifier.weight(1f)
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    Crossfade(
                        targetState = uiState.currentTab,
                        animationSpec = tween(durationMillis = 220),
                        label = "tab_transition"
                    ) { tab ->
                        when (tab) {
                            BoutiqueTab.HOME -> HomeScreen(
                                wishlistIds = uiState.validWishlistIds,
                                subscribedEmail = uiState.newsletterSubscribedEmail,
                                onExploreCollection = viewModel::openShopWithCategory,
                                onNavigate = viewModel::selectTab,
                                onProductClick = viewModel::openProduct,
                                onWishlistClick = viewModel::toggleWishlist,
                                onSubscribeNewsletter = viewModel::subscribeNewsletter
                            )

                            BoutiqueTab.SHOP -> ShopScreen(
                                products = uiState.filteredProducts,
                                selectedCategory = uiState.selectedCategory,
                                showSavedOnly = uiState.showSavedOnly,
                                isSearchActive = uiState.isSearchActive,
                                searchQuery = uiState.searchQuery,
                                wishlistIds = uiState.validWishlistIds,
                                subscribedEmail = uiState.newsletterSubscribedEmail,
                                onSelectCategory = viewModel::selectCategory,
                                onToggleSavedOnly = viewModel::toggleSavedOnly,
                                onUpdateSearch = viewModel::updateSearchQuery,
                                onClearSearch = { viewModel.updateSearchQuery("") },
                                onProductClick = viewModel::openProduct,
                                onWishlistClick = viewModel::toggleWishlist,
                                onSubscribeNewsletter = viewModel::subscribeNewsletter,
                                onNavigate = viewModel::selectTab
                            )

                            BoutiqueTab.ABOUT -> AboutScreen(
                                subscribedEmail = uiState.newsletterSubscribedEmail,
                                onNavigate = viewModel::selectTab,
                                onSubscribeNewsletter = viewModel::subscribeNewsletter
                            )

                            BoutiqueTab.CONTACT -> ContactScreen(
                                contactSubmitted = uiState.contactSubmitted,
                                subscribedEmail = uiState.newsletterSubscribedEmail,
                                onSubmitContact = viewModel::markContactSubmitted,
                                onResetContact = viewModel::resetContactForm,
                                onSubscribeNewsletter = viewModel::subscribeNewsletter,
                                onNavigate = viewModel::selectTab
                            )
                        }
                    }
                }
            }
        }
    }

    uiState.selectedProduct?.let { product ->
        ProductDetailSheet(
            product = product,
            isWishlisted = product.id in uiState.validWishlistIds,
            onDismiss = viewModel::closeProduct,
            onToggleWishlist = viewModel::toggleWishlist,
            onAddToBag = viewModel::addToBag
        )
    }

    if (uiState.isBagOpen) {
        ShoppingBagSheet(
            entries = uiState.validBagEntries,
            subtotalKes = uiState.bagSubtotalKsh,
            deliveryFeeLabel = uiState.deliveryFeeLabel,
            totalKes = uiState.estimatedTotalKsh,
            hasPlaceholderItems = uiState.hasPlaceholderItemsInBag,
            onDismiss = viewModel::closeBag,
            onUpdateQty = viewModel::updateBagQuantity,
            onRemove = viewModel::removeFromBag,
            onClearBag = viewModel::clearBag,
            onExploreShop = { viewModel.openShopWithCategory(ProductCategory.ALL) }
        )
    }
}
