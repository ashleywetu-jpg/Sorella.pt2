package com.example.data

import com.example.model.AvailabilityStatus
import com.example.model.Product
import com.example.model.ProductCategory

/**
 * Catalogue built directly from the original uploaded photographs inside:
 *   public/images/product/sunglasses/
 *
 * To add a new product later:
 *   1. Drop the photograph into the matching `public/images/product/<category>/` folder.
 *   2. Add one `Product(...)` entry below with a unique `id` and exact `assetPath`.
 *   3. Set its price in `ProductPrices.kt` (leave `null` until confirmed).
 */
object SunglassesCatalog {

    private const val BASE_DIR = "images/product/sunglasses"
    private const val DETAILS_NOTE =
        "Visual details noted directly from the studio photograph. Dimensions, material specifications, and lens protection ratings to be confirmed."

    val items: List<Product> = listOf(
        Product(
            id = "sun_01",
            name = "Ivory Rectangular Sunglasses",
            subtitle = "Rectangular · Dark Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Slim white-ivory rounded rectangular full-rim frame fitted with dark tinted lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Beach square glasses.jpg",
            colorName = "Ivory White",
            colorHex = 0xFFF4F1EB,
            isFeatured = true
        ),
        Product(
            id = "sun_02",
            name = "Black & Silver Browline Frames",
            subtitle = "Browline · Clear Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Half-rim browline frame combining a glossy black upper brow bar, thin silver metal lower rims, and clear reflective lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Browline glasses.jpg",
            colorName = "Black & Silver",
            colorHex = 0xFF232221
        ),
        Product(
            id = "sun_03",
            name = "Black Gold-Bar Cat-Eye Frames",
            subtitle = "Cat-Eye · Clear Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Bold angular black cat-eye square frame accented with a slender gold-tone metal bar along the top brow line and clear lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Cat eye metal frame (black).jpg",
            colorName = "Black & Gold",
            colorHex = 0xFF1F1E1C,
            isFeatured = true
        ),
        Product(
            id = "sun_04",
            name = "Sharp Slim Black Cat-Eye Sunglasses",
            subtitle = "Cat-Eye · Dark Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Narrow pointed black cat-eye frame with tapered outer corners and dark smoke-tinted lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Cat eye y2k.jpg",
            colorName = "Gloss Black",
            colorHex = 0xFF1C1B1A
        ),
        Product(
            id = "sun_05",
            name = "Black Wraparound Y2K Sunglasses",
            subtitle = "Wraparound · Dark Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Curved narrow black wraparound frame with dark tinted lenses and wide contoured side arms.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Depop womens.jpg",
            colorName = "Gloss Black",
            colorHex = 0xFF20201F
        ),
        Product(
            id = "sun_06",
            name = "Gold-Trim Rimless Rectangular Sunglasses",
            subtitle = "Rimless · Dark Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Rimless rectangular dark-grey lenses joined by a curved gold-tone metal bridge, minimalist gold-tone side hinges, and black temple tips.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Metal square frame rimless sunglasses.jpg",
            colorName = "Gold & Charcoal",
            colorHex = 0xFFC8A96B,
            isFeatured = true
        ),
        Product(
            id = "sun_07",
            name = "Oversized Square Two-Tone Sunglasses",
            subtitle = "Square · Dark Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Oversized black square front with dark lenses, small silver corner rivets, and translucent smoky-grey temples.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Ray ban polarised.jpg",
            colorName = "Black & Smoke Grey",
            colorHex = 0xFF3A3A3A
        ),
        Product(
            id = "sun_08",
            name = "Narrow Black Rectangular Sunglasses",
            subtitle = "Rectangular · Dark Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Compact glossy black chunky rectangular frame fitted with dark smoke-tinted lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Square frame glasses.jpg",
            colorName = "Gloss Black",
            colorHex = 0xFF1E1D1B
        ),
        Product(
            id = "sun_09",
            name = "Flat-Top Black Shield Sunglasses",
            subtitle = "Flat-Top · Dark Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Bold flat-top oversized black shield-style sunglasses with dark lenses and small metallic dot accents at the upper corners.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Square rimless.png",
            colorName = "Jet Black",
            colorHex = 0xFF191918
        ),
        Product(
            id = "sun_10",
            name = "Amber-Lens Geometric Square Sunglasses",
            subtitle = "Square · Amber Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Chunky dark geometric square frame with silver corner pins and warm yellow-amber tinted lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Square yellowframe.jpg",
            colorName = "Black & Amber",
            colorHex = 0xFFD7A526,
            isFeatured = true
        ),
        Product(
            id = "sun_11",
            name = "Chunky Black Square Clear Frames",
            subtitle = "Square · Clear Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Sculpted heavyweight glossy black square frame with wide temples and clear non-tinted lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Thick square framed.jpg",
            colorName = "Gloss Black",
            colorHex = 0xFF1D1C1B
        ),
        Product(
            id = "sun_12",
            name = "Everyday Black Rectangular Clear Frames",
            subtitle = "Classic · Clear Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Clean glossy black soft-rectangular frame with clear lenses and minimal silver corner accents.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/Unisex rectangular plastic frames.jpg",
            colorName = "Black",
            colorHex = 0xFF222120
        ),
        Product(
            id = "sun_13",
            name = "Star-Accent Smoke Shield Sunglasses",
            subtitle = "Shield · Y2K",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Curved rimless one-piece shield frame with cool smoke-blue tinted lenses, glossy black temples, and raised silver star emblems at the hinges.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/blue lens y2k.jpg",
            colorName = "Smoke Blue & Silver",
            colorHex = 0xFF5F6978
        ),
        Product(
            id = "sun_14",
            name = "Textured Black Slim Cat-Eye Frames",
            subtitle = "Cat-Eye · Clear Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Pointed slim black cat-eye frame with subtle faceted lower-rim texture, slender gold-tone arms, and lightly tinted clear lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/cat eye bayonneta.jpg",
            colorName = "Black & Gold",
            colorHex = 0xFF232220
        ),
        Product(
            id = "sun_15",
            name = "Deep Burgundy Oval Clear Frames",
            subtitle = "Oval · Clear Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Translucent deep wine-burgundy glossy oval frame with clear lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/deep red oval.png",
            colorName = "Deep Burgundy",
            colorHex = 0xFF5D1318
        ),
        Product(
            id = "sun_16",
            name = "Metallic Silver Wraparound Sunglasses",
            subtitle = "Wraparound · Y2K",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Sculpted matte-metallic silver wraparound frame with wide curved temples and dark black lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/grey y2k.jpg",
            colorName = "Metallic Silver",
            colorHex = 0xFFA9ADB1
        ),
        Product(
            id = "sun_17",
            name = "Scarlet Red Oval Clear Frames",
            subtitle = "Oval · Clear Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Slim glossy scarlet-red oval frame fitted with clear lenses and matching red temples.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/red bayonneta.jpg",
            colorName = "Scarlet Red",
            colorHex = 0xFFB71C1C
        ),
        Product(
            id = "sun_18",
            name = "Red Gold-Bar Cat-Eye Frames",
            subtitle = "Cat-Eye · Clear Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Angular bright-red cat-eye square frame topped with a thin gold-tone metal brow bar and clear lenses.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/red cat eye metal frame.jpg",
            colorName = "Red & Gold",
            colorHex = 0xFFC21E1A
        ),
        Product(
            id = "sun_19",
            name = "Clear Star-Accent Shield Sunglasses",
            subtitle = "Shield · Y2K",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Transparent curved rimless shield frame with clear reflective lenses and raised metallic star accents along the temples.",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/y2k colorless.jpg",
            colorName = "Crystal Clear",
            colorHex = 0xFFD9DCE0
        ),
        Product(
            id = "sun_20",
            name = "Black & Yellow Aviator Sunglasses",
            subtitle = "Aviator · Yellow Lens",
            category = ProductCategory.SUNGLASSES,
            availability = AvailabilityStatus.AVAILABLE,
            description = "Bold black keyhole-bridge aviator frame with yellow tinted lenses and subtle gold-tone temple bar accents (pictured alongside a dark rectangular frame; this listing is for the yellow-lens aviator).",
            detailsNote = DETAILS_NOTE,
            assetPath = "$BASE_DIR/yellow lens aviator.jpg",
            colorName = "Black & Yellow",
            colorHex = 0xFFD2A425
        )
    )
}
