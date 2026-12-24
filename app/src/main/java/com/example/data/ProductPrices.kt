package com.example.data

/**
 * CENTRAL PRICE MANAGEMENT — SORELLA KENYA
 *
 * Edit any product's selling price here in Kenyan Shillings (KSh).
 * - Enter an integer (e.g. `1500` -> displays as `KSh 1,500`) to set a live price.
 * - Leave a price as `null` to display the clearly marked placeholder (`KSh — (Price TBD)`).
 *
 * Changing a price here automatically updates:
 *   • Product Cards
 *   • Product Detail Sheet
 *   • Shopping Bag item prices, subtotals, delivery threshold, and estimated totals
 */
object ProductPrices {

    const val CURRENCY_SYMBOL = "KSh"
    const val PLACEHOLDER_LABEL = "KSh — (Price TBD)"
    const val PLACEHOLDER_SHORT = "Price TBD"

    const val FREE_DELIVERY_THRESHOLD_KSH = 300
    const val STANDARD_DELIVERY_FEE_KSH = "It depends with your location"

    private val pricesById: Map<String, Int?> = mapOf(
        // Sunglasses Collection (public/images/product/sunglasses/)
        "sun_01" to null, // Ivory Rectangular Sunglasses
        "sun_02" to null, // Black & Silver Browline Frames
        "sun_03" to null, // Black Gold-Bar Cat-Eye Frames
        "sun_04" to null, // Sharp Slim Black Cat-Eye Sunglasses
        "sun_05" to null, // Black Wraparound Y2K Sunglasses
        "sun_06" to null, // Gold-Trim Rimless Rectangular Sunglasses
        "sun_07" to null, // Oversized Square Two-Tone Sunglasses
        "sun_08" to null, // Narrow Black Rectangular Sunglasses
        "sun_09" to null, // Flat-Top Black Shield Sunglasses
        "sun_10" to null, // Amber-Lens Geometric Square Sunglasses
        "sun_11" to null, // Chunky Black Square Clear Frames
        "sun_12" to null, // Everyday Black Rectangular Clear Frames
        "sun_13" to null, // Star-Accent Smoke Shield Sunglasses
        "sun_14" to null, // Textured Black Slim Cat-Eye Frames
        "sun_15" to null, // Deep Burgundy Oval Clear Frames
        "sun_16" to null, // Metallic Silver Wraparound Sunglasses
        "sun_17" to null, // Scarlet Red Oval Clear Frames
        "sun_18" to null, // Red Gold-Bar Cat-Eye Frames
        "sun_19" to null, // Clear Star-Accent Shield Sunglasses
        "sun_20" to null  // Black & Yellow Aviator Sunglasses
    )

    /** Returns the configured KSh price for [productId], or `null` if not yet priced. */
    fun getPrice(productId: String): Int? = pricesById[productId]
}

/** Formats an integer amount into Kenyan Shillings (e.g., `1500` -> `"KSh 1,500"`). */
fun Int.formatKsh(): String {
    val grouped = toString().reversed().chunked(3).joinToString(",").reversed()
    return "${ProductPrices.CURRENCY_SYMBOL} $grouped"
}
