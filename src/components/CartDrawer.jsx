import { useState } from 'react';
import { getProductById } from '../data/catalog';
import {
  PLACEHOLDER_SHORT,
  STANDARD_DELIVERY_FEE_LABEL,
  formatKsh,
  getProductPrice,
} from '../data/productPrices';
import { buildWhatsAppOrderUrl, computeCartSummary } from '../utils/whatsapp';

export default function CartDrawer({
  isOpen,
  cart,
  onClose,
  onUpdateQty,
  onRemoveItem,
  onClearCart,
  onExploreShop,
}) {
  const [customer, setCustomer] = useState({
    fullName: '',
    phone: '',
    location: '',
    notes: '',
  });
  const [errors, setErrors] = useState({});
  const [lastOrderUrl, setLastOrderUrl] = useState('');

  if (!isOpen) return null;

  const validItems = cart.filter((entry) => getProductById(entry.productId) !== null);
  const { hasTbd, subtotalLabel } = computeCartSummary(validItems);

  const handleClose = () => {
    setErrors({});
    setLastOrderUrl('');
    onClose();
  };

  const handleOrderOnWhatsApp = (e) => {
    e.preventDefault();
    const nextErrors = {};
    if (!customer.fullName.trim()) nextErrors.fullName = 'Please enter your name.';
    if (!customer.phone.trim()) nextErrors.phone = 'Please enter your phone number.';
    if (!customer.location.trim()) nextErrors.location = 'Please enter your delivery location.';
    setErrors(nextErrors);
    if (Object.keys(nextErrors).length > 0) return;

    const url = buildWhatsAppOrderUrl({ items: validItems, customer });
    setLastOrderUrl(url);
    window.open(url, '_blank', 'noopener,noreferrer');
  };

  const handleFieldChange = (field, value) => {
    setCustomer((prev) => ({ ...prev, [field]: value }));
    if (errors[field]) {
      setErrors((prev) => ({ ...prev, [field]: '' }));
    }
    if (lastOrderUrl) {
      setLastOrderUrl('');
    }
  };

  return (
    <div
      className="backdrop backdrop-end"
      onClick={handleClose}
      role="dialog"
      aria-modal="true"
      aria-label="Shopping cart and checkout"
    >
      <aside className="drawer-card" onClick={(e) => e.stopPropagation()}>
        <div className="drawer-header">
          <div>
            <h2>Checkout</h2>
            {validItems.length > 0 && (
              <span style={{ fontSize: '0.78rem', color: 'var(--stone)' }}>
                Your cart stays saved until you clear it
              </span>
            )}
          </div>
          <button
            type="button"
            className="icon-btn"
            onClick={handleClose}
            aria-label="Close checkout"
          >
            ✕
          </button>
        </div>

        {validItems.length === 0 ? (
          <div className="empty-state" style={{ marginTop: 40 }}>
            <h3>Your cart is empty</h3>
            <p>Explore our sunglasses collection and add your favorite frames.</p>
            <button
              type="button"
              className="btn btn-primary"
              style={{ marginTop: 14 }}
              onClick={() => {
                handleClose();
                onExploreShop();
              }}
            >
              Explore Shop
            </button>
          </div>
        ) : (
          <div style={{ flex: 1 }}>
            {validItems.map((entry) => {
              const product = getProductById(entry.productId);
              if (!product) return null;
              const unitPrice = getProductPrice(product.id);
              const hasPrice = typeof unitPrice === 'number' && !Number.isNaN(unitPrice);
              return (
                <div className="cart-item" key={entry.productId}>
                  <img src={product.image} alt={product.name} className="cart-item-img" />
                  <div className="cart-item-info">
                    <div style={{ display: 'flex', justifyContent: 'space-between', gap: 8 }}>
                      <h4 className="cart-item-title">{product.name}</h4>
                      <button
                        type="button"
                        className="link-btn"
                        style={{ minHeight: 28, padding: 0 }}
                        onClick={() => onRemoveItem(entry.productId)}
                        aria-label={`Remove ${product.name}`}
                      >
                        Remove
                      </button>
                    </div>
                    <span style={{ fontSize: '0.76rem', color: 'var(--stone)' }}>
                      ID: {product.id.toUpperCase()} · Qty {entry.quantity}
                    </span>
                    <div className="qty-row">
                      <div className="qty-stepper">
                        <button
                          type="button"
                          onClick={() => onUpdateQty(entry.productId, -1)}
                          aria-label="Decrease quantity"
                        >
                          −
                        </button>
                        <span>{entry.quantity}</span>
                        <button
                          type="button"
                          onClick={() => onUpdateQty(entry.productId, 1)}
                          aria-label="Increase quantity"
                        >
                          +
                        </button>
                      </div>
                      <span className={`product-price ${!hasPrice ? 'placeholder' : ''}`}>
                        {hasPrice ? formatKsh(unitPrice * entry.quantity) : PLACEHOLDER_SHORT}
                      </span>
                    </div>
                  </div>
                </div>
              );
            })}

            <div style={{ marginTop: 18 }}>
              <div className="summary-row total" style={{ borderTop: 'none', paddingTop: 0 }}>
                <span>Subtotal</span>
                <span style={{ textAlign: 'right' }}>{subtotalLabel}</span>
              </div>
              <div className="summary-row">
                <span style={{ color: 'var(--stone)' }}>Delivery</span>
                <span style={{ textAlign: 'right' }}>{STANDARD_DELIVERY_FEE_LABEL}</span>
              </div>
            </div>

            {hasTbd && (
              <div className="notice-box">
                Some items are marked <em>Price TBD</em>. Their prices will be confirmed on
                WhatsApp and are not counted as zero.
              </div>
            )}

            <form onSubmit={handleOrderOnWhatsApp} noValidate style={{ marginTop: 18 }}>
              <div className="form-field">
                <label htmlFor="checkout-name">Name</label>
                <input
                  id="checkout-name"
                  className="input"
                  value={customer.fullName}
                  onChange={(e) => handleFieldChange('fullName', e.target.value)}
                  placeholder="Your full name"
                  autoComplete="name"
                />
                {errors.fullName && <div className="form-error">{errors.fullName}</div>}
              </div>

              <div className="form-field">
                <label htmlFor="checkout-phone">Phone</label>
                <input
                  id="checkout-phone"
                  type="tel"
                  className="input"
                  value={customer.phone}
                  onChange={(e) => handleFieldChange('phone', e.target.value)}
                  placeholder="e.g. 0700 123 456"
                  autoComplete="tel"
                />
                {errors.phone && <div className="form-error">{errors.phone}</div>}
              </div>

              <div className="form-field">
                <label htmlFor="checkout-location">Delivery Location</label>
                <input
                  id="checkout-location"
                  className="input"
                  value={customer.location}
                  onChange={(e) => handleFieldChange('location', e.target.value)}
                  placeholder="Estate, town, or pickup point"
                />
                {errors.location && <div className="form-error">{errors.location}</div>}
              </div>

              <div className="form-field">
                <label htmlFor="checkout-notes">Note (Optional)</label>
                <textarea
                  id="checkout-notes"
                  className="input textarea"
                  style={{ minHeight: 72 }}
                  value={customer.notes}
                  onChange={(e) => handleFieldChange('notes', e.target.value)}
                  placeholder="Any delivery instructions or questions"
                />
              </div>

              <button type="submit" className="btn btn-whatsapp btn-full">
                Order on WhatsApp
              </button>
            </form>

            {lastOrderUrl && (
              <div className="notice-box" style={{ marginTop: 12 }}>
                WhatsApp opened with your order details. Your cart is kept until you clear it. If
                nothing opened,{' '}
                <a
                  href={lastOrderUrl}
                  target="_blank"
                  rel="noopener noreferrer"
                  style={{ color: 'var(--whatsapp)', fontWeight: 500, textDecoration: 'underline' }}
                >
                  open WhatsApp here
                </a>
                .
              </div>
            )}

            <div style={{ display: 'flex', justifyContent: 'center', marginTop: 10 }}>
              <button
                type="button"
                className="link-btn"
                onClick={() => {
                  setLastOrderUrl('');
                  onClearCart();
                }}
              >
                Clear Cart
              </button>
            </div>
          </div>
        )}
      </aside>
    </div>
  );
}
