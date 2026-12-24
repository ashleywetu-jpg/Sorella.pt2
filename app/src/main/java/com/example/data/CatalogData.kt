package com.example.data

import com.example.model.BrandPillar
import com.example.model.FaqItem
import com.example.model.FeaturedEdit
import com.example.model.Product
import com.example.model.ProductCategory

/**
 * Central Sorella Kenya product catalogue.
 * Only categories that actually contain products are shown in the store.
 * Prices are managed centrally in [ProductPrices].
 */
object CatalogData {

    /**
     * Add future category lists here as real product photos are uploaded:
     * e.g., HandbagsCatalog.items, JewelleryCatalog.items, WatchesCatalog.items, AccessoriesCatalog.items
     */
    val products: List<Product> = buildList {
        addAll(SunglassesCatalog.items)
    }

    /** Only returns categories that currently have at least one real product. */
    val activeCategories: List<ProductCategory>
        get() = ProductCategory.entries.filter { category ->
            category == ProductCategory.ALL || products.any { it.category == category }
        }

    /** Curated homepage featured edits built strictly from real uploaded photographs. */
    val featuredEdits: List<FeaturedEdit> = listOf(
        FeaturedEdit(
            id = "edit_rimless",
            eyebrow = "EDIT 01",
            title = "Rimless & Minimal",
            description = "Clean geometric silhouettes with subtle metallic bridges and dark tinted lenses.",
            targetCategory = ProductCategory.SUNGLASSES,
            searchFilter = "rimless",
            assetPath = "images/product/sunglasses/Metal square frame rimless sunglasses.jpg"
        ),
        FeaturedEdit(
            id = "edit_cateye",
            eyebrow = "EDIT 02",
            title = "Sculpted Cat-Eye",
            description = "Pointed angular frames in gloss black, crimson red, and slender gold trim.",
            targetCategory = ProductCategory.SUNGLASSES,
            searchFilter = "cat-eye",
            assetPath = "images/product/sunglasses/Cat eye y2k.jpg"
        ),
        FeaturedEdit(
            id = "edit_y2k",
            eyebrow = "EDIT 03",
            title = "Y2K & Shield",
            description = "Curved wraparound frames, star-accent shields, and metallic silver silhouettes.",
            targetCategory = ProductCategory.SUNGLASSES,
            searchFilter = "y2k",
            assetPath = "images/product/sunglasses/grey y2k.jpg"
        )
    )

    val brandPillars: List<BrandPillar> = listOf(
        BrandPillar(
            index = "01",
            title = "Curated Selection",
            description = "Every piece in our Nairobi boutique is hand-picked for distinctive shape, balanced proportion, and effortless daily wear."
        ),
        BrandPillar(
            index = "02",
            title = "Honest Photography",
            description = "We showcase actual product photographs from our own inventory — what you see is genuinely what you receive."
        ),
        BrandPillar(
            index = "03",
            title = "Timeless Minimalism",
            description = "Warm neutral aesthetics and considered statement accents designed to elevate any modern wardrobe."
        )
    )

    val faqs: List<FaqItem> = listOf(
        FaqItem(
            question = "Do you offer nationwide delivery in Kenya?",
            answer = "Yes. Orders within Nairobi arrive within 24–48 hours (complimentary over KSh 15,000). Courier delivery to Mombasa, Kisumu, Nakuru, and Nanyuki takes 2–3 business days."
        ),
        FaqItem(
            question = "Why do some items show Price TBD?",
            answer = "Prices are updated centrally in Kenyan Shillings (KSh) as stock is confirmed. You can still save pieces to your bag now and confirm final pricing before checkout."
        ),
        FaqItem(
            question = "Which categories are launching next?",
            answer = "Sunglasses are available now. Handbags, Jewellery, Watches, and Other Accessories will appear automatically as new inventory photographs are added."
        ),
        FaqItem(
            question = "How do I inquire about a specific pair?",
            answer = "Tap any item to note its unique product ID (for example SUN_06), then send us a message or reach our Nairobi studio by email or phone."
        )
    )

    fun getProductById(id: String): Product? = products.find { it.id == id }
}
