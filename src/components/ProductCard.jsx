import { getDisplayPrice, getProductPrice } from '../data/productPrices';

export default function ProductCard({ product, isWishlisted, onSelect, onToggleWishlist }) {
  const hasPlaceholder = getProductPrice(product.id) === null;

  return (
    <article
      className="product-card"
      onClick={() => onSelect(product)}
      role="button"
      tabIndex={0}
      onKeyDown={(e) => {
        if (e.key === 'Enter' || e.key === ' ') {
          e.preventDefault();
          onSelect(product);
        }
      }}
    >
      <div className="product-media">
        <img src={product.image} alt={`${product.name} — ${product.subtitle}`} loading="lazy" />
        <span className="status-badge">{product.availability}</span>
        <button
          type="button"
          className={`wishlist-btn ${isWishlisted ? 'saved' : ''}`}
          aria-label={isWishlisted ? 'Remove from saved' : 'Save piece'}
          onClick={(e) => {
            e.stopPropagation();
            onToggleWishlist(product);
          }}
        >
          <svg
            width="17"
            height="17"
            viewBox="0 0 24 24"
            fill={isWishlisted ? 'currentColor' : 'none'}
            stroke="currentColor"
            strokeWidth="1.7"
          >
            <path d="M12 20.5s-7.5-4.7-9.2-9.1C1.7 8.4 3.6 5.5 6.8 5.5c2 0 3.5 1.1 5.2 3 1.7-1.9 3.2-3 5.2-3 3.2 0 5.1 2.9 4 5.9-1.7 4.4-9.2 9.1-9.2 9.1Z" />
          </svg>
        </button>
      </div>

      <div className="product-meta">
        <span className="color-swatch" style={{ backgroundColor: product.colorHex }} />
        <span className="product-subtitle">{product.subtitle}</span>
      </div>
      <h3 className="product-name">{product.name}</h3>
      <span className={`product-price ${hasPlaceholder ? 'placeholder' : ''}`}>
        {getDisplayPrice(product.id)}
      </span>
    </article>
  );
}
