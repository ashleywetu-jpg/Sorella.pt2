import { useState } from 'react';
import { getProductById } from '../data/catalog';
import {
  PLACEHOLDER_SHORT,
  STANDARD_DELIVERY_FEE_LABEL,
  formatKsh,
  getProductPrice,
} from '../data/productPrices';
import { buildWhatsAppOrderUrl } from '../utils/whatsapp';

export default function CartDrawer({
  isOpen,
  cart,
  onClose,
  onUpdateQty,
  onRemoveItem,
  onClearCart,
  onExploreShop,
  onCompleteOrder,
}) {
  const [showCheckout, setShowCheckout] = useState(false);
  const [orderDone, setOrderDone] = useState(null);
  const [customer, setCustomer] = useState({
    fullName: '',
    phone: '',
    location: '',
    notes: '',
  });
  const [errors, setErrors] = useState({});

  if (!isOpen) return null;

  const validItems = cart.filter((entry) => getProductById(entry.productId) !== null);
  let knownSubtotal = 0;
  let hasTbd = false;

  validItems.forEach((entry) => {
    const price = getProductPrice(entry.productId);
    if (price !== null) {
      knownSubtotal += price * entry.quantity;
    } else {
      hasTbd = true;
    }
  });

  const subtotalLabel =
    knownSubtotal === 0 && hasTbd
      ? PLACEHOLDER_SHORT
      : hasTbd
        ? `${formatKsh(knownSubtotal)} + TBD`
        : formatKsh(knownSubtotal);

  const whatsappUrl = buildWhatsAppOrderUrl({
    items: validItems,
    customer: customer.fullName || customer.phone || customer.location ? customer : null,
  });

  const handleCheckoutSubmit = (e) => {
    e.preventDefault();
    const nextErrors = {};
    if (!customer.fullName.trim()) nextErrors.fullName = 'Please enter your full name.';
    if (!customer.phone.trim()) nextErrors.phone = 'Please enter your phone number.';
    if (!customer.location.trim()) nextErrors.location = 'Please enter your delivery location.';
    setErrors(nextErrors);
    if (Object.keys(nextErrors).length > 0) return;

    const orderRecord = {
      id: `SK-${Date.now().toString().slice(-6)}`,
      createdAt: new Date().toISOString(),
      customer: { ...customer },
      items: validItems,
      subtotalLabel,
      delivery: STANDARD_DELIVERY_FEE_LABEL,
    };
    onCompleteOrder(orderRecord);
    setOrderDone(orderRecord);
    setShowCheckout(false);
  };

  const resetAndClose = () => {
    setOrderDone(null);
    setShowCheckout(false);
    setErrors({});
    onClose();
  };

  return (
    <div className="backdrop backdrop-end" onClick={resetAndClose} role="dialog" aria-modal="true" aria-label="Shopping cart">
      <aside className="drawer-card" onClick={(e) => e.stopPropagation()}>
        <div className="drawer-header">
          <div>
            <h2>Shopping Cart</h2>
            {validItems.length > 0 && !orderDone && (
              <span style={{ fontSize: '0.78rem', color: 'var(--stone)' }}>
                Saved locally in your browser
              </span>
            )}
          </div>
          <button type="button" className="icon-btn" onClick={resetAndClose} aria-label="Close shopping cart">
            ✕
          </button>
        </div>

        {orderDone ? (
          <div style={{ padding: '32px 0', textAlign: 'center' }}>
            <span className="eyebrow">Order Saved</span>
            <h3 className="serif" style={{ fontSize: '1.8rem', margin: '10px 0 8px' }}>
              Thank you, {orderDone.customer.fullName}
            </h3>
            <p style={{ color: 'var(--stone)', fontSize: '0.9rem' }}>
              Order reference <strong>{orderDone.id}</strong> has been saved locally. Delivery:{' '}
              {STANDARD_DELIVERY_FEE_LABEL}. You can also send this order straight to WhatsApp below.
            </p>
            <a
              href={buildWhatsAppOrderUrl({ items: orderDone.items, customer: orderDone.customer })}
              target="_blank"
              rel="noopener noreferrer"
              className="btn btn-whatsapp btn-full"
              style={{ marginTop: 18 }}
            >
              Send Order on WhatsApp
            </a>
            <button
              type="button"
              className="btn btn-outline btn-full"
              style={{ marginTop: 10 }}
              onClick={resetAndClose}
            >
              Continue Browsing
            </button>
          </div>
        ) : validItems.length === 0 ? (
          <div className="empty-state" style={{ marginTop: 40 }}>
            <h3>Your cart is empty</h3>
            <p>Explore our sunglasses collection and save your favorite frames directly in this browser.</p>
            <button
              type="button"
              className="btn btn-primary"
              style={{ marginTop: 14 }}
              onClick={() => {
                resetAndClose();
                onExploreShop();
              }}
            >
              Explore Shop
            </button>
          </div>
        ) : (
          <>
            <div style={{ flex: 1 }}>
              {validItems.map((entry) => {
                const product = getProductById(entry.productId);
                if (!product) return null;
                const unitPrice = getProductPrice(product.id);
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
                        ID: {product.id.toUpperCase()} · {product.colorName}
                      </span>
                      <div className="qty-row">
                        <div className="qty-stepper">
                          <button type="button" onClick={() => onUpdateQty(entry.productId, -1)} aria-label="Decrease quantity">
                            −
                          </button>
                          <span>{entry.quantity}</span>
                          <button type="button" onClick={() => onUpdateQty(entry.productId, 1)} aria-label="Increase quantity">
                            +
                          </button>
                        </div>
                        <span className={`product-price ${unitPrice === null ? 'placeholder' : ''}`}>
                          {unitPrice !== null ? formatKsh(unitPrice * entry.quantity) : PLACEHOLDER_SHORT}
                        </span>
                      </div>
                    </div>
                  </div>
                );
              })}

              <div style={{ marginTop: 18 }}>
                <div className="summary-row">
                  <span style={{ color: 'var(--stone)' }}>Subtotal</span>
                  <span>{subtotalLabel}</span>
                </div>
                <div className="summary-row">
                  <span style={{ color: 'var(--stone)' }}>Delivery</span>
                  <span style={{ textAlign: 'right' }}>{STANDARD_DELIVERY_FEE_LABEL}</span>
                </div>
                <div className="summary-row total">
                  <span>Estimated Total</span>
                  <span>{subtotalLabel}</span>
                </div>
              </div>

              <div className="notice-box">
                Items marked <em>Price TBD</em> are confirmed in KSh before final dispatch. Your
                cart is saved locally in your browser.
              </div>

              {showCheckout ? (
                <form onSubmit={handleCheckoutSubmit} style={{ marginTop: 14 }}>
                  <h3 className="serif" style={{ fontSize: '1.35rem', margin: '0 0 12px' }}>
                    Customer Checkout
                  </h3>
                  <div className="form-field">
                    <label htmlFor="checkout-name">Full Name</label>
                    <input
                      id="checkout-name"
                      className="input"
                      value={customer.fullName}
                      onChange={(e) => setCustomer({ ...customer, fullName: e.target.value })}
                      placeholder="e.g. Amani Mwangi"
                    />
                    {errors.fullName && <div className="form-error">{errors.fullName}</div>}
                  </div>
                  <div className="form-field">
                    <label htmlFor="checkout-phone">Phone / M-Pesa Number</label>
                    <input
                      id="checkout-phone"
                      className="input"
                      value={customer.phone}
                      onChange={(e) => setCustomer({ ...customer, phone: e.target.value })}
                      placeholder="e.g. 0700 123 456"
                    />
                    {errors.phone && <div className="form-error">{errors.phone}</div>}
                  </div>
                  <div className="form-field">
                    <label htmlFor="checkout-location">Delivery Location</label>
                    <input
                      id="checkout-location"
                      className="input"
                      value={customer.location}
                      onChange={(e) => setCustomer({ ...customer, location: e.target.value })}
                      placeholder="Estate, town, or pickup point"
                    />
                    {errors.location && <div className="form-error">{errors.location}</div>}
                  </div>
                  <div className="form-field">
                    <label htmlFor="checkout-notes">Order Notes (Optional)</label>
                    <textarea
                      id="checkout-notes"
                      className="input textarea"
                      style={{ minHeight: 72 }}
                      value={customer.notes}
                      onChange={(e) => setCustomer({ ...customer, notes: e.target.value })}
                      placeholder="Preferred delivery time or questions"
                    />
                  </div>
                  <button type="submit" className="btn btn-primary btn-full">
                    Confirm Local Order
                  </button>
                  <button
                    type="button"
                    className="btn btn-outline btn-full"
                    style={{ marginTop: 8 }}
                    onClick={() => setShowCheckout(false)}
                  >
                    Back to Cart
                  </button>
                </form>
              ) : (
                <div style={{ display: 'flex', flexDirection: 'column', gap: 10 }}>
                  <button
                    type="button"
                    className="btn btn-primary btn-full"
                    onClick={() => setShowCheckout(true)}
                  >
                    Proceed to Checkout
                  </button>
                  <a
                    href={whatsappUrl}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="btn btn-whatsapp btn-full"
                  >
                    Order via WhatsApp
                  </a>
                  <button type="button" className="link-btn" style={{ alignSelf: 'center' }} onClick={onClearCart}>
                    Clear Cart
                  </button>
                </div>
              )}
            </div>
          </>
        )}
      </aside>
    </div>
  );
}
