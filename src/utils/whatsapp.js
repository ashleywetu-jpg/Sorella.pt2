import { STORE_INFO, getProductById } from '../data/catalog';
import {
  PLACEHOLDER_SHORT,
  STANDARD_DELIVERY_FEE_LABEL,
  formatKsh,
  getProductPrice,
} from '../data/productPrices';

/**
 * Calculates cart subtotal and TBD status without ever treating Price TBD items as zero.
 */
export function computeCartSummary(items = []) {
  let knownSubtotal = 0;
  let hasKnownPrice = false;
  let hasTbd = false;

  items.forEach((item) => {
    const product = getProductById(item.productId);
    if (!product) return;
    const unitPrice = getProductPrice(product.id);
    if (typeof unitPrice === 'number' && !Number.isNaN(unitPrice)) {
      knownSubtotal += unitPrice * item.quantity;
      hasKnownPrice = true;
    } else {
      hasTbd = true;
    }
  });

  let subtotalLabel;
  if (hasTbd && !hasKnownPrice) {
    subtotalLabel = 'Price will be confirmed';
  } else if (hasTbd) {
    subtotalLabel = `${formatKsh(knownSubtotal)} (plus TBD items to be confirmed)`;
  } else {
    subtotalLabel = formatKsh(knownSubtotal);
  }

  return { knownSubtotal, hasKnownPrice, hasTbd, subtotalLabel };
}

/**
 * Generates a pre-filled WhatsApp ordering link (wa.me/254785218491) with URL-encoded
 * order items, quantities, subtotal in KSh, delivery note, and customer details.
 */
export function buildWhatsAppOrderUrl({ items = [], customer = null }) {
  const lines = ['Hello Sorella Kenya,', 'I would like to place an order:', ''];
  const { hasTbd, subtotalLabel } = computeCartSummary(items);

  let itemNumber = 0;
  items.forEach((item) => {
    const product = getProductById(item.productId);
    if (!product) return;
    itemNumber += 1;
    const unitPrice = getProductPrice(product.id);
    const hasPrice = typeof unitPrice === 'number' && !Number.isNaN(unitPrice);
    const linePrice = hasPrice
      ? formatKsh(unitPrice * item.quantity)
      : `${PLACEHOLDER_SHORT} (price will be confirmed)`;
    lines.push(
      `${itemNumber}. ${product.name} (${product.id.toUpperCase()}) × ${item.quantity} — ${linePrice}`
    );
  });

  lines.push('');
  lines.push(`Subtotal: ${subtotalLabel}`);
  if (hasTbd) {
    lines.push('Note: Items marked Price TBD are not counted as zero; their prices will be confirmed.');
  }
  lines.push(`Delivery: ${STANDARD_DELIVERY_FEE_LABEL}`);

  if (customer) {
    const fullName = customer.fullName?.trim();
    const phone = customer.phone?.trim();
    const location = customer.location?.trim();
    const notes = customer.notes?.trim();

    if (fullName || phone || location || notes) {
      lines.push('');
      lines.push('Customer Details:');
      if (fullName) lines.push(`Name: ${fullName}`);
      if (phone) lines.push(`Phone: ${phone}`);
      if (location) lines.push(`Delivery Location: ${location}`);
      if (notes) lines.push(`Note: ${notes}`);
    }
  }

  lines.push('');
  lines.push('Thank you!');

  const text = encodeURIComponent(lines.join('\n'));
  return `https://wa.me/${STORE_INFO.whatsappNumber}?text=${text}`;
}
