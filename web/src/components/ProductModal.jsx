import { getDetailDisplayPrice, getProductPrice } from '../data/productPrices';
import { buildWhatsAppOrderUrl } from '../utils/whatsapp';

export default function ProductModal({ product, isWishlisted, onClose, onAddToCart, onToggleWishlist }) {
  if (!product) return null;
  const hasPlaceholder = getProductPrice(product.id) === null;
  const whatsappUrl = buildWhatsAppOrderUrl({
    items: [{ productId: product.id, quantity: 1 }],
  });

  return (
    <div className="backdrop" onClick={onClose} role="dialog" aria-modal="true" aria-label={product.name}>
      <div className="modal-card" onClick={(e) => e.stopPropagation()}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 14 }}>
          <span className="eyebrow">{product.category}</span>
          <button type="button" className="icon-btn" onClick={onClose} aria-label="Close product details">
            ✕
          </button>
        </div>

        <div className="modal-grid">
          <div className="modal-photo">
            <img src={product.image} alt={product.name} />
          </div>

          <div>
            <h2 className="serif" style={{ fontSize: '1.95rem', fontWeight: 500, margin: '0 0 6px' }}>
              {product.name}
            </h2>
            <p style={{ margin: '0 0 10px', color: 'var(--stone)', fontSize: '0.9rem' }}>
              <span
                className="color-swatch"
                style={{ backgroundColor: product.colorHex, display: 'inline-block', marginRight: 8 }}
              />
              {product.subtitle} · {product.colorName}
            </p>

            <p
              className={`product-price ${hasPlaceholder ? 'placeholder' : ''}`}
              style={{ fontSize: '1.08rem', margin: '0 0 14px' }}
            >
              {getDetailDisplayPrice(product.id)}
            </p>

            <div style={{ display: 'flex', alignItems: 'center', gap: 10, marginBottom: 16 }}>
              <span className="status-badge" style={{ position: 'static', border: '1px solid var(--divider)' }}>
                {product.availability}
              </span>
              <span style={{ fontSize: '0.78rem', color: 'var(--stone)' }}>
                ID: {product.id.toUpperCase()}
              </span>
            </div>

            <p style={{ color: 'var(--stone)', fontSize: '0.95rem', margin: '0 0 20px' }}>
              {product.description}
            </p>

            <div style={{ display: 'flex', gap: 10, marginBottom: 10 }}>
              <button
                type="button"
                className="btn btn-primary"
                style={{ flex: 1 }}
                onClick={() => onAddToCart(product)}
              >
                Add to Cart
              </button>
              <button
                type="button"
                className="btn btn-outline"
                onClick={() => onToggleWishlist(product)}
                aria-label={isWishlisted ? 'Remove from saved' : 'Save piece'}
                style={{ padding: '0 16px' }}
              >
                {isWishlisted ? 'Saved' : 'Save'}
              </button>
            </div>

            <a
              href={whatsappUrl}
              target="_blank"
              rel="noopener noreferrer"
              className="btn btn-whatsapp btn-full"
            >
              Order via WhatsApp
            </a>

            <div className="notice-box" style={{ marginTop: 18 }}>
              <strong style={{ display: 'block', marginBottom: 4, color: 'var(--bronze)' }}>
                Details &amp; Notes
              </strong>
              {product.detailsNote}
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
