package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.BoutiqueTab
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.ui.components.BoutiqueFooter
import com.example.ui.components.ProductCard

@Composable
fun ShopScreen(
    products: List<Product>,
    selectedCategory: ProductCategory,
    showSavedOnly: Boolean,
    isSearchActive: Boolean,
    searchQuery: String,
    wishlistIds: Set<String>,
    subscribedEmail: String,
    onSelectCategory: (ProductCategory) -> Unit,
    onToggleSavedOnly: () -> Unit,
    onUpdateSearch: (String) -> Unit,
    onClearSearch: () -> Unit,
    onProductClick: (Product) -> Unit,
    onWishlistClick: (Product) -> Unit,
    onSubscribeNewsletter: (String) -> Unit,
    onNavigate: (BoutiqueTab) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("shop_screen_list")
    ) {
        item(key = "shop_header") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 960.dp)
                    .padding(horizontal = 24.dp)
                    .padding(top = 28.dp, bottom = 12.dp)
            ) {
                Text(
                    text = "SEASON 01 EDIT",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = stringResource(R.string.shop_title),
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.shop_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                AnimatedVisibility(visible = isSearchActive || searchQuery.isNotEmpty()) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onUpdateSearch,
                        placeholder = { Text(stringResource(R.string.search_placeholder)) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = onClearSearch,
                                    modifier = Modifier.testTag("clear_search_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Close,
                                        contentDescription = stringResource(R.string.cd_close),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        ),
                        shape = RoundedCornerShape(4.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                            .testTag("shop_search_input")
                    )
                }
            }
        }

        item(key = "category_chips") {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 12.dp)
            ) {
                com.example.data.CatalogData.activeCategories.forEach { category ->
                    val selected = !showSavedOnly && category == selectedCategory
                    FilterPill(
                        label = category.label,
                        selected = selected,
                        onClick = {
                            if (showSavedOnly) onToggleSavedOnly()
                            onSelectCategory(category)
                        },
                        modifier = Modifier.testTag("category_chip_${category.name.lowercase()}")
                    )
                }
                FilterPill(
                    label = "${stringResource(R.string.filter_saved)} (${wishlistIds.size})",
                    selected = showSavedOnly,
                    leadingIcon = {
                        Icon(
                            imageVector = if (showSavedOnly) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = null,
                            tint = if (showSavedOnly) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(14.dp)
                        )
                    },
                    onClick = onToggleSavedOnly,
                    modifier = Modifier.testTag("filter_saved_chip")
                )
            }
        }

        item(key = "results_count") {
            Text(
                text = if (products.size == 1) "1 piece" else "${products.size} pieces",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 14.dp)
            )
        }

        item(key = "product_grid") {
            if (products.isEmpty()) {
                EmptyShopState(
                    showSavedOnly = showSavedOnly,
                    onReset = {
                        if (showSavedOnly) onToggleSavedOnly()
                        onSelectCategory(ProductCategory.ALL)
                        onClearSearch()
                    }
                )
            } else {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .padding(bottom = 48.dp)
                ) {
                    val columns = when {
                        maxWidth >= 900.dp -> 4
                        maxWidth >= 600.dp -> 3
                        else -> 2
                    }
                    val rows = products.chunked(columns)
                    Column(
                        verticalArrangement = Arrangement.spacedBy(26.dp),
                        modifier = Modifier.widthIn(max = 1120.dp)
                    ) {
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

        item(key = "shop_footer") {
            BoutiqueFooter(
                subscribedEmail = subscribedEmail,
                onSubscribe = onSubscribeNewsletter,
                onNavigate = onNavigate
            )
        }
    }
}

@Composable
private fun FilterPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    Surface(
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onBackground,
        shape = RoundedCornerShape(3.dp),
        border = BorderStroke(
            width = 0.85.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        ),
        modifier = modifier
            .height(48.dp)
            .clickable(onClick = onClick)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            if (leadingIcon != null) leadingIcon()
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.5.sp,
                    letterSpacing = 1.2.sp,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                )
            )
        }
    }
}

@Composable
private fun EmptyShopState(
    showSavedOnly: Boolean,
    onReset: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 56.dp)
    ) {
        Icon(
            imageVector = if (showSavedOnly) Icons.Outlined.FavoriteBorder else Icons.Outlined.SearchOff,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.size(38.dp)
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = stringResource(
                if (showSavedOnly) R.string.empty_saved_title else R.string.empty_search_title
            ),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stringResource(
                if (showSavedOnly) R.string.empty_saved_body else R.string.empty_search_body
            ),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedButton(
            onClick = onReset,
            shape = RoundedCornerShape(3.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier
                .height(48.dp)
                .testTag("empty_shop_reset_button")
        ) {
            Text(
                text = "VIEW ALL PIECES",
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}
