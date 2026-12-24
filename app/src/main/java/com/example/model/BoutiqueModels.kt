package com.example.model

import com.example.data.ProductPrices
import com.example.data.formatKsh

enum class BoutiqueTab(val route: String, val label: String) {
    HOME("home", "Home"),
    SHOP("shop", "Shop"),
    ABOUT("about", "About"),
    CONTACT("contact", "Contact")
}

enum class ProductCategory(val label: String) {
    ALL("All"),
    SUNGLASSES("Sunglasses"),
    HANDBAGS("Handbags"),
    JEWELLERY("Jewellery"),
    WATCHES("Watches"),
    OTHER_ACCESSORIES("Other Accessories")
}

enum class AvailabilityStatus(val label: String) {
    AVAILABLE("Available"),
    IN_STOCK("In Stock"),
    LIMITED("Limited Piece")
}

data class Product(
    val id: String,
    val name: String,
    val subtitle: String,
    val category: ProductCategory,
    val availability: AvailabilityStatus = AvailabilityStatus.AVAILABLE,
    val description: String,
    val detailsNote: String,
    /**
     * Relative path inside `public/` (mounted directly into Android assets).
     * Example: "images/product/sunglasses/Beach square glasses.jpg"
     */
    val assetPath: String,
    val colorName: String,
    val colorHex: Long,
    val sizes: List<String> = listOf("One Size"),
    val isFeatured: Boolean = false
) {
    /** Always resolved live from the central [ProductPrices] file. */
    val priceKsh: Int?
        get() = ProductPrices.getPrice(id)

    val displayPrice: String
        get() = priceKsh?.formatKsh() ?: ProductPrices.PLACEHOLDER_SHORT

    val detailDisplayPrice: String
        get() = priceKsh?.formatKsh() ?: ProductPrices.PLACEHOLDER_LABEL

    val hasPlaceholderPrice: Boolean
        get() = priceKsh == null

    val isEyewear: Boolean
        get() = category == ProductCategory.SUNGLASSES
}

data class FeaturedEdit(
    val id: String,
    val eyebrow: String,
    val title: String,
    val description: String,
    val targetCategory: ProductCategory,
    val searchFilter: String = "",
    val assetPath: String
)

data class BagEntry(
    val productId: String,
    val size: String,
    val quantity: Int
)

data class BrandPillar(
    val index: String,
    val title: String,
    val description: String
)

data class FaqItem(
    val question: String,
    val answer: String
)
