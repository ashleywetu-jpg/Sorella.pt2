package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Patterns
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.BoutiqueTab
import com.example.model.Product

@Composable
fun EditorialAsyncImage(
    @DrawableRes imageRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    alignment: Alignment = Alignment.TopCenter
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(imageRes)
    } else {
        null
    }
    AsyncImage(
        model = imageRes,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        alignment = alignment,
        modifier = modifier
    )
}

/**
 * Builds a properly encoded Android asset URI that preserves spaces and parentheses
 * in original uploaded filenames (e.g. `Beach square glasses.jpg`).
 */
fun buildAssetUri(assetPath: String): Uri {
    val builder = Uri.Builder()
        .scheme("file")
        .authority("")
        .appendPath("android_asset")
    assetPath.split('/').filter { it.isNotEmpty() }.forEach { segment ->
        builder.appendPath(segment)
    }
    return builder.build()
}

@Composable
fun AssetPhoto(
    assetPath: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    alignment: Alignment = Alignment.Center
) {
    val uri = remember(assetPath) { buildAssetUri(assetPath) }
    AsyncImage(
        model = uri,
        contentDescription = contentDescription,
        contentScale = contentScale,
        alignment = alignment,
        modifier = modifier
    )
}

@Composable
fun ProductPhoto(
    product: Product,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    AssetPhoto(
        assetPath = product.assetPath,
        contentDescription = "${product.name}, ${product.subtitle}",
        contentScale = contentScale,
        alignment = Alignment.Center,
        modifier = modifier
    )
}

@Composable
fun SorellaTopBar(
    bagCount: Int,
    onLogoClick: () -> Unit,
    onSearchClick: () -> Unit,
    onBagClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.background.copy(alpha = 0.96f),
        tonalElevation = 0.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(horizontal = 8.dp)
            ) {
                IconButton(
                    onClick = onSearchClick,
                    modifier = Modifier.testTag("top_search_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = stringResource(R.string.cd_toggle_search),
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.small)
                        .clickable(onClick = onLogoClick)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                        .testTag("brand_wordmark_button")
                ) {
                    Text(
                        text = stringResource(R.string.brand_wordmark),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 18.sp,
                            letterSpacing = 3.2.sp,
                            fontWeight = FontWeight.Medium
                        ),
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1
                    )
                    Text(
                        text = stringResource(R.string.brand_tagline).uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 8.5.sp,
                            letterSpacing = 2.4.sp
                        ),
                        color = MaterialTheme.colorScheme.secondary
                    )
                }

                IconButton(
                    onClick = onBagClick,
                    modifier = Modifier.testTag("top_bag_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingBag,
                            contentDescription = stringResource(R.string.cd_open_bag),
                            tint = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.size(22.dp)
                        )
                        if (bagCount > 0) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .size(16.dp)
                                    .background(
                                        color = MaterialTheme.colorScheme.secondary,
                                        shape = CircleShape
                                    )
                            ) {
                                Text(
                                    text = if (bagCount > 9) "9+" else bagCount.toString(),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 9.sp,
                                        letterSpacing = 0.sp,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = MaterialTheme.colorScheme.onSecondary
                                )
                            }
                        }
                    }
                }
            }
            HorizontalDivider(
                thickness = 0.75.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)
            )
        }
    }
}

fun tabIcon(tab: BoutiqueTab, selected: Boolean): ImageVector = when (tab) {
    BoutiqueTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
    BoutiqueTab.SHOP -> if (selected) Icons.Filled.Storefront else Icons.Outlined.Storefront
    BoutiqueTab.ABOUT -> if (selected) Icons.Filled.Info else Icons.Outlined.Info
    BoutiqueTab.CONTACT -> if (selected) Icons.Filled.Mail else Icons.Outlined.MailOutline
}

@Composable
fun SorellaBottomBar(
    currentTab: BoutiqueTab,
    onSelectTab: (BoutiqueTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.navigationBarsPadding()) {
            HorizontalDivider(
                thickness = 0.75.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
            )
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
            ) {
                BoutiqueTab.entries.forEach { tab ->
                    val selected = tab == currentTab
                    val tint = if (selected) {
                        MaterialTheme.colorScheme.onBackground
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f)
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(64.dp)
                            .clickable { onSelectTab(tab) }
                            .testTag("nav_${tab.route}")
                    ) {
                        Icon(
                            imageVector = tabIcon(tab, selected),
                            contentDescription = tab.label,
                            tint = tint,
                            modifier = Modifier.size(21.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = tab.label.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(
                                letterSpacing = 1.3.sp,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                            ),
                            color = tint,
                            maxLines = 1
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Box(
                            modifier = Modifier
                                .width(18.dp)
                                .height(1.5.dp)
                                .background(
                                    if (selected) MaterialTheme.colorScheme.secondary else Color.Transparent
                                )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SorellaNavigationRail(
    currentTab: BoutiqueTab,
    onSelectTab: (BoutiqueTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        modifier = modifier
    ) {
        Row {
            NavigationRail(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface,
                header = {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "SK",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            letterSpacing = 2.sp
                        ),
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            ) {
                BoutiqueTab.entries.forEach { tab ->
                    val selected = tab == currentTab
                    NavigationRailItem(
                        selected = selected,
                        onClick = { onSelectTab(tab) },
                        icon = {
                            Icon(
                                imageVector = tabIcon(tab, selected),
                                contentDescription = tab.label,
                                modifier = Modifier.size(22.dp)
                            )
                        },
                        label = {
                            Text(
                                text = tab.label.uppercase(),
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            selectedTextColor = MaterialTheme.colorScheme.onBackground,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("rail_${tab.route}")
                    )
                }
            }
            HorizontalDivider(
                modifier = Modifier
                    .width(0.75.dp)
                    .fillMaxSize(),
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)
            )
        }
    }
}

@Composable
fun SectionHeading(
    eyebrow: String,
    title: String,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(20.dp)
                    .height(1.dp)
                    .background(MaterialTheme.colorScheme.secondary)
            )
            Text(
                text = eyebrow,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f)
            )
            if (actionLabel != null && onActionClick != null) {
                TextButton(
                    onClick = onActionClick,
                    modifier = Modifier.testTag("section_action_${eyebrow.lowercase().replace(' ', '_')}")
                ) {
                    Text(
                        text = actionLabel.uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.4.sp),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = actionLabel,
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    isWishlisted: Boolean,
    onProductClick: (Product) -> Unit,
    onWishlistClick: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onProductClick(product) }
            .testTag("product_card_${product.id}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(if (product.isEyewear) 0.92f else 0.75f)
                .clip(RoundedCornerShape(4.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            ProductPhoto(
                product = product,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Black.copy(alpha = 0.14f), Color.Transparent)
                        )
                    )
            )

            val badgeText = product.availability.label.uppercase()
            Surface(
                color = MaterialTheme.colorScheme.background.copy(alpha = 0.92f),
                shape = RoundedCornerShape(2.dp),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp)
            ) {
                Text(
                    text = badgeText,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                )
            }

            IconButton(
                onClick = { onWishlistClick(product) },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .testTag("wishlist_${product.id}")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(32.dp)
                        .background(
                            color = MaterialTheme.colorScheme.background.copy(alpha = 0.85f),
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = if (isWishlisted) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = stringResource(R.string.cd_wishlist),
                        tint = if (isWishlisted) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(9.dp)
                    .background(Color(product.colorHex), CircleShape)
                    .border(0.75.dp, MaterialTheme.colorScheme.outline, CircleShape)
            )
            Text(
                text = product.subtitle.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = product.name,
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp, lineHeight = 22.sp),
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = product.displayPrice,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (product.hasPlaceholderPrice) FontWeight.Normal else FontWeight.Medium,
                fontStyle = if (product.hasPlaceholderPrice) FontStyle.Italic else FontStyle.Normal
            ),
            color = if (product.hasPlaceholderPrice) {
                MaterialTheme.colorScheme.secondary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            }
        )
    }
}

@Composable
fun BoutiqueFooter(
    subscribedEmail: String,
    onSubscribe: (String) -> Unit,
    onNavigate: (BoutiqueTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var emailInput by rememberSaveable { mutableStateOf("") }
    var emailError by rememberSaveable { mutableStateOf<String?>(null) }

    Surface(
        color = Color(0xFF23201C),
        contentColor = Color(0xFFF5F0E8),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 840.dp)
                .padding(horizontal = 24.dp, vertical = 40.dp)
        ) {
            Text(
                text = stringResource(R.string.brand_wordmark),
                style = MaterialTheme.typography.headlineMedium.copy(
                    letterSpacing = 4.sp,
                    fontSize = 22.sp
                ),
                color = Color(0xFFF5F0E8)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.footer_address_short),
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFCBBFA9)
            )

            Spacer(modifier = Modifier.height(28.dp))
            HorizontalDivider(thickness = 0.6.dp, color = Color(0xFF423B34))
            Spacer(modifier = Modifier.height(24.dp))

            // Newsletter signup
            Text(
                text = stringResource(R.string.footer_newsletter_title),
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFFF5F0E8)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.footer_newsletter_body),
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFC0B6A6)
            )
            Spacer(modifier = Modifier.height(14.dp))

            if (subscribedEmail.isNotBlank()) {
                Surface(
                    color = Color(0xFF312C26),
                    shape = MaterialTheme.shapes.small,
                    border = BorderStroke(0.75.dp, Color(0xFFB99B79))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = stringResource(R.string.footer_newsletter_saved),
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = Color(0xFFF5F0E8)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = subscribedEmail,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFB99B79)
                        )
                    }
                }
            } else {
                OutlinedTextField(
                    value = emailInput,
                    onValueChange = {
                        emailInput = it
                        emailError = null
                    },
                    placeholder = {
                        Text(
                            text = stringResource(R.string.footer_newsletter_hint),
                            color = Color(0xFF9F9586)
                        )
                    },
                    isError = emailError != null,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            if (Patterns.EMAIL_ADDRESS.matcher(emailInput.trim()).matches()) {
                                onSubscribe(emailInput.trim())
                                emailInput = ""
                            } else {
                                emailError = "Please enter a valid email address."
                            }
                        }
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color(0xFFF5F0E8),
                        unfocusedTextColor = Color(0xFFF5F0E8),
                        focusedBorderColor = Color(0xFFB99B79),
                        unfocusedBorderColor = Color(0xFF564D43),
                        cursorColor = Color(0xFFB99B79),
                        focusedContainerColor = Color(0xFF2B2722),
                        unfocusedContainerColor = Color(0xFF2B2722)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("footer_newsletter_input")
                )
                if (emailError != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = emailError.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE09F8E)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = {
                        if (Patterns.EMAIL_ADDRESS.matcher(emailInput.trim()).matches()) {
                            onSubscribe(emailInput.trim())
                            emailInput = ""
                        } else {
                            emailError = "Please enter a valid email address."
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB99B79),
                        contentColor = Color(0xFF23201C)
                    ),
                    shape = RoundedCornerShape(3.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("footer_newsletter_submit")
                ) {
                    Text(
                        text = stringResource(R.string.footer_newsletter_cta).uppercase(),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
            HorizontalDivider(thickness = 0.6.dp, color = Color(0xFF423B34))
            Spacer(modifier = Modifier.height(24.dp))

            // Footer links & contact columns
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "EXPLORE",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFB99B79)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BoutiqueTab.entries.forEach { tab ->
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFEDE6DA),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onNavigate(tab) }
                                .padding(vertical = 8.dp)
                                .testTag("footer_link_${tab.route}")
                        )
                    }
                }
                Column(modifier = Modifier.weight(1.3f)) {
                    Text(
                        text = "CONTACT",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFB99B79)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    val email = stringResource(R.string.footer_contact_email)
                    val phone = stringResource(R.string.footer_contact_phone)
                    Text(
                        text = email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFEDE6DA),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { launchEmail(context, email) }
                            .padding(vertical = 8.dp)
                            .testTag("footer_email_link")
                    )
                    Text(
                        text = phone,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFEDE6DA),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { launchDialer(context, phone) }
                            .padding(vertical = 8.dp)
                            .testTag("footer_phone_link")
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "FOLLOW",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFB99B79)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        SocialLinkText(
                            label = stringResource(R.string.social_instagram),
                            onClick = { launchUrl(context, "https://www.instagram.com/") }
                        )
                        SocialLinkText(
                            label = stringResource(R.string.social_pinterest),
                            onClick = { launchUrl(context, "https://www.pinterest.com/") }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
            HorizontalDivider(thickness = 0.6.dp, color = Color(0xFF423B34))
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.footer_copyright),
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFA29788),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun SocialLinkText(label: String, onClick: () -> Unit) {
    Text(
        text = label,
        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
        color = Color(0xFFEDE6DA),
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp)
    )
}

fun launchEmail(context: Context, email: String, subject: String = "Sorella Kenya Inquiry") {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:$email")
        putExtra(Intent.EXTRA_SUBJECT, subject)
    }
    runCatching { context.startActivity(intent) }
}

fun launchDialer(context: Context, phone: String) {
    val intent = Intent(Intent.ACTION_DIAL).apply {
        data = Uri.parse("tel:$phone")
    }
    runCatching { context.startActivity(intent) }
}

fun launchUrl(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    runCatching { context.startActivity(intent) }
}
