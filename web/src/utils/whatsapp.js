import { STORE_INFO, getProductById } from '../data/catalog';
import {
  PLACEHOLDER_SHORT,
  STANDARD_DELIVERY_FEE_LABEL,
  formatKsh,
  getProductPrice,
} from '../data/productPrices';

/**
 * Generates a pre-filled WhatsApp ordering link for either a single product
 * or the full shopping cart (with optional customer checkout details).
 */
export function buildWhatsAppOrderUrl({ items = [], customer = null }) {
  const lines = ['Hello Sorella Kenya,', 'I would like to place an order:', ''];

  let knownSubtotal = 0;
  let hasTbd = false;

  items.forEach((item, index) => {
    const product = getProductById(item.productId);
    if (!product) return;
    const unitPrice = getProductPrice(product.id);
    const linePrice =
      unitPrice !== null ? formatKsh(unitPrice * item.quantity) : PLACEHOLDER_SHORT;
    if (unitPrice !== null) {
      knownSubtotal += unitPrice * item.quantity;
    } else {
      hasTbd = true;
    }
    lines.push(
      `${index + 1}. ${product.name} (${product.id.toUpperCase()}) × ${item.quantity} — ${linePrice}`
    );
  });

  lines.push('');
  if (hasTbd && knownSubtotal === 0) {
    lines.push(`Subtotal: ${PLACEHOLDER_SHORT}`);
  } else if (hasTbd) {
    lines.push(`Subtotal: ${formatKsh(knownSubtotal)} + TBD`);
  } else {
    lines.push(`Subtotal: ${formatKsh(knownSubtotal)}`);
  }
  lines.push(`Delivery: ${STANDARD_DELIVERY_FEE_LABEL}`);

  if (customer) {
    lines.push('');
    lines.push('Customer Details:');
    if (customer.fullName) lines.push(`Name: ${customer.fullName}`);
    if (customer.phone) lines.push(`Phone: ${customer.phone}`);
    if (customer.location) lines.push(`Delivery Location: ${customer.location}`);
    if (customer.notes) lines.push(`Notes: ${customer.notes}`);
  }

  lines.push('');
  lines.push('Thank you!');

  const text = encodeURIComponent(lines.join('\n'));
  return `https://wa.me/${STORE_INFO.whatsappNumber}?text=${text}`;
}
