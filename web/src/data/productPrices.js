/**
 * CENTRAL PRICE MANAGEMENT — SORELLA KENYA (JavaScript)
 *
 * Edit any product's selling price here in Kenyan Shillings (KSh).
 * - Set a number (e.g., 1500 -> displays as "KSh 1,500") to publish a live price.
 * - Leave a price as `null` to display the clearly marked placeholder ("KSh — (Price TBD)").
 *
 * Changing a price here automatically updates:
 *   • Product cards
 *   • Product detail modal
 *   • Shopping cart items, subtotals, and totals
 *   • WhatsApp order message & checkout summary
 */

export const CURRENCY_SYMBOL = 'KSh';
export const PLACEHOLDER_LABEL = 'KSh — (Price TBD)';
export const PLACEHOLDER_SHORT = 'Price TBD';

// Mirrored directly from your latest delivery policy edit
export const FREE_DELIVERY_THRESHOLD_KSH = 300;
export const STANDARD_DELIVERY_FEE_LABEL = 'It depends with your location';

export const PRODUCT_PRICES = {
  // Sunglasses Collection (public/images/product/sunglasses/)
  sun_01: null, // Ivory Rectangular Sunglasses
  sun_02: null, // Black & Silver Browline Frames
  sun_03: null, // Black Gold-Bar Cat-Eye Frames
  sun_04: null, // Sharp Slim Black Cat-Eye Sunglasses
  sun_05: null, // Black Wraparound Y2K Sunglasses
  sun_06: null, // Gold-Trim Rimless Rectangular Sunglasses
  sun_07: null, // Oversized Square Two-Tone Sunglasses
  sun_08: null, // Narrow Black Rectangular Sunglasses
  sun_09: null, // Flat-Top Black Shield Sunglasses
  sun_10: null, // Amber-Lens Geometric Square Sunglasses
  sun_11: null, // Chunky Black Square Clear Frames
  sun_12: null, // Everyday Black Rectangular Clear Frames
  sun_13: null, // Star-Accent Smoke Shield Sunglasses
  sun_14: null, // Textured Black Slim Cat-Eye Frames
  sun_15: null, // Deep Burgundy Oval Clear Frames
  sun_16: null, // Metallic Silver Wraparound Sunglasses
  sun_17: null, // Scarlet Red Oval Clear Frames
  sun_18: null, // Red Gold-Bar Cat-Eye Frames
  sun_19: null, // Clear Star-Accent Shield Sunglasses
  sun_20: null, // Black & Yellow Aviator Sunglasses
};

/** Returns the configured KSh price for a product ID, or `null` if not yet priced. */
export function getProductPrice(productId) {
  return PRODUCT_PRICES[productId] ?? null;
}

/** Formats a numeric amount into Kenyan Shillings (e.g., 1500 -> "KSh 1,500"). */
export function formatKsh(amount) {
  if (typeof amount !== 'number' || Number.isNaN(amount)) {
    return PLACEHOLDER_SHORT;
  }
  return `${CURRENCY_SYMBOL} ${amount.toLocaleString('en-KE')}`;
}

export function getDisplayPrice(productId) {
  const price = getProductPrice(productId);
  return price === null ? PLACEHOLDER_SHORT : formatKsh(price);
}

export function getDetailDisplayPrice(productId) {
  const price = getProductPrice(productId);
  return price === null ? PLACEHOLDER_LABEL : formatKsh(price);
}
