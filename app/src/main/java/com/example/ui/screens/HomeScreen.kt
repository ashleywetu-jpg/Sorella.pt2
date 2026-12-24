package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CatalogData
import com.example.model.BoutiqueTab
import com.example.model.FeaturedEdit
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.ui.components.AssetPhoto
import com.example.ui.components.BoutiqueFooter
import com.example.ui.components.ProductCard
import com.example.ui.components.SectionHeading

private const val HERO_SUNGLASSES_ASSET =
    "images/product/sunglasses/Metal square frame rimless sunglasses.jpg"

@Composable
fun HomeScreen(
    wishlistIds: Set<String>,
    subscribedEmail: String,
    onExploreCollection: (ProductCategory, String) -> Unit,
    onNavigate: (BoutiqueTab) -> Unit,
    onProductClick: (Product) -> Unit,
    onWishlistClick: (Product) -> Unit,
    onSubscribeNewsletter: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val featuredProducts = CatalogData.products.filter { it.isFeatured }.ifEmpty {
        CatalogData.products.take(4)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("home_screen_list")
    ) {
        // 1. Editorial Hero Banner featuring actual uploaded sunglasses photography
        item(key = "hero") {
            HeroBanner(
                onExploreClick = { onExploreCollection(ProductCategory.SUNGLASSES, "") },
                onStoryClick = { onNavigate(BoutiqueTab.ABOUT) }
            )
        }

        // 2. Subtle Brand Strip
        item(key = "ticker") {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    EditorialMetaLabel("NAIROBI BOUTIQUE")
                    EditorialMetaDot()
                    EditorialMetaLabel("${CatalogData.products.size} SUNGLASSES")
                    EditorialMetaDot()
                    EditorialMetaLabel("PRICES IN KSH")
                }
            }
        }

        // 3. Curated Edits (using actual uploaded sunglasses photography only)
        item(key = "featured_collections") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp)
            ) {
                SectionHeading(
                    eyebrow = stringResource(R.string.section_collections_eyebrow),
                    title = stringResource(R.string.section_collections_title),
                    actionLabel = stringResource(R.string.action_view_all),
                    onActionClick = { onExploreCollection(ProductCategory.SUNGLASSES, "") },
                    modifier = Modifier
                        .padding(horizontal = 24.dp)
                        .widthIn(max = 960.dp)
                )
                Spacer(modifier = Modifier.height(18.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(CatalogData.featuredEdits, key = { it.id }) { edit ->
                        FeaturedEditCard(
                            edit = edit,
                            onClick = { onExploreCollection(edit.targetCategory, edit.searchFilter) }
                        )
                    }
                }
            }
        }

        // 4. Selected Eyewear Preview Grid (actual inventory only)
        item(key = "featured_products") {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(top = 48.dp)
            ) {
                SectionHeading(
                    eyebrow = stringResource(R.string.section_arrivals_eyebrow),
                    title = stringResource(R.string.section_arrivals_title),
                    actionLabel = stringResource(R.string.action_view_all),
                    onActionClick = { onExploreCollection(ProductCategory.ALL, "") },
                    modifier = Modifier.widthIn(max = 960.dp)
                )
                Spacer(modifier = Modifier.height(18.dp))

                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 960.dp)
                ) {
                    val columns = if (maxWidth >= 680.dp) 4 else 2
                    val rows = featuredProducts.chunked(columns)
                    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                        rows.forEach { rowItems ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                rowItems.forEach { product ->
                                    ProductCard(
                                        product = product,
                                        isWishlisted = product.id in wishlistIds,
                                        onProductClick = onProductClick,
                                        onWishlistClick = onWishlistClick,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                repeat(columns - rowItems.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }

        // 5. Minimalist Typographic Promotional Banner (no mockup dress imagery)
        item(key = "promo_banner") {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(top = 48.dp)
            ) {
                PromoBannerCard(
                    onContactClick = { onNavigate(BoutiqueTab.CONTACT) },
                    modifier = Modifier.widthIn(max = 960.dp)
                )
            }
        }

        // 6. Brand Introduction Section
        item(key = "brand_intro") {
            BrandIntroductionSection(
                onReadStory = { onNavigate(BoutiqueTab.ABOUT) }
            )
        }

        // 7. Full Boutique Footer
        item(key = "footer") {
            BoutiqueFooter(
                subscribedEmail = subscribedEmail,
                onSubscribe = onSubscribeNewsletter,
                onNavigate = onNavigate
            )
        }
    }
}

@Composable
private fun HeroBanner(
    onExploreClick: () -> Unit,
    onStoryClick: () -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val aspect = if (maxWidth >= 680.dp) 1.65f else 0.86f
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(aspect)
                .background(Color(0xFF292622))
        ) {
            AssetPhoto(
                assetPath = HERO_SUNGLASSES_ASSET,
                contentDescription = "Sorella Kenya Gold-Trim Rimless Rectangular Sunglasses",
                contentScale = ContentScale.Crop,
                alignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.0f to Color.Black.copy(alpha = 0.08f),
                                0.42f to Color.Black.copy(alpha = 0.16f),
                                0.72f to Color(0xFF1E1B18).copy(alpha = 0.72f),
                                1.0f to Color(0xFF1E1B18).copy(alpha = 0.90f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .widthIn(max = 580.dp)
                    .padding(horizontal = 24.dp, vertical = 32.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .width(24.dp)
                            .height(1.dp)
                            .background(Color(0xFFB99B79))
                    )
                    Text(
                        text = stringResource(R.string.hero_eyebrow),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFE7D6BE)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = stringResource(R.string.hero_title),
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 42.sp,
                        lineHeight = 45.sp
                    ),
                    color = Color(0xFFF5F0E8)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = stringResource(R.string.hero_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFFECE4D8),
                    maxLines = 3
                )

                Spacer(modifier = Modifier.height(22.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = onExploreClick,
                        shape = RoundedCornerShape(3.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFF5F0E8),
                            contentColor = Color(0xFF292622)
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("hero_explore_button")
                    ) {
                        Text(
                            text = stringResource(R.string.hero_cta_primary).uppercase(),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    OutlinedButton(
                        onClick = onStoryClick,
                        shape = RoundedCornerShape(3.dp),
                        border = BorderStroke(1.dp, Color(0xFFF5F0E8).copy(alpha = 0.72f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color(0xFFF5F0E8)
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("hero_story_button")
                    ) {
                        Text(
                            text = stringResource(R.string.hero_cta_secondary).uppercase(),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EditorialMetaLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 1.2.sp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1
    )
}

@Composable
private fun EditorialMetaDot() {
    Text(
        text = "·",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.secondary
    )
}

@Composable
private fun FeaturedEditCard(
    edit: FeaturedEdit,
    onClick: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(6.dp),
        border = BorderStroke(0.75.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f)),
        modifier = Modifier
            .width(248.dp)
            .clickable(onClick = onClick)
            .testTag("collection_card_${edit.id}")
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.95f)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                AssetPhoto(
                    assetPath = edit.assetPath,
                    contentDescription = edit.title,
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = edit.eyebrow,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = edit.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = edit.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun PromoBannerCard(
    onContactClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color(0xFF292622),
        shape = RoundedCornerShape(6.dp),
        border = BorderStroke(0.75.dp, Color(0xFFB99B79).copy(alpha = 0.55f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 520.dp)
                .padding(horizontal = 28.dp, vertical = 34.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(20.dp)
                        .height(1.dp)
                        .background(Color(0xFFB99B79))
                )
                Text(
                    text = stringResource(R.string.promo_eyebrow),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFFD8C2A6)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.promo_title),
                style = MaterialTheme.typography.headlineLarge,
                color = Color(0xFFF5F0E8)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.promo_body),
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFE7DFD2)
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = onContactClick,
                shape = RoundedCornerShape(3.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFB99B79),
                    contentColor = Color(0xFF23201C)
                ),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("promo_book_fitting_button")
            ) {
                Text(
                    text = stringResource(R.string.promo_cta).uppercase(),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun BrandIntroductionSection(
    onReadStory: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp, vertical = 52.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.widthIn(max = 580.dp)
        ) {
            Text(
                text = stringResource(R.string.brand_intro_eyebrow),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.brand_intro_title),
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.brand_intro_body),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider(
                modifier = Modifier.width(64.dp),
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = stringResource(R.string.brand_intro_quote),
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Normal
                ),
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(26.dp))
            OutlinedButton(
                onClick = onReadStory,
                shape = RoundedCornerShape(3.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("brand_intro_story_button")
            ) {
                Text(
                    text = stringResource(R.string.brand_intro_cta).uppercase(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
