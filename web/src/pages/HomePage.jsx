import ProductCard from '../components/ProductCard';
import { FEATURED_EDITS, HERO_IMAGE, PRODUCTS } from '../data/catalog';
import { STANDARD_DELIVERY_FEE_LABEL } from '../data/productPrices';

export default function HomePage({
  wishlist,
  onNavigate,
  onOpenShop,
  onSelectProduct,
  onToggleWishlist,
}) {
  const featuredProducts = PRODUCTS.filter((product) => product.isFeatured);

  return (
    <main>
      <section className="hero" aria-label="Sorella Kenya hero banner">
        <img
          src={HERO_IMAGE}
          alt="Sorella Kenya curated sunglasses collection"
          className="hero-img"
        />
        <div className="hero-scrim" aria-hidden="true" />
        <div className="container">
          <div className="hero-content">
            <span className="eyebrow" style={{ color: 'var(--sand)' }}>
              Nairobi Boutique
            </span>
            <h1>
              Quiet Form.
              <br />
              Modern Eyewear.
            </h1>
            <p>
              A minimalist Kenyan boutique featuring our actual uploaded sunglasses inventory,
              honest photography, and effortless ordering via checkout or WhatsApp.
            </p>
            <div className="hero-actions">
              <button
                type="button"
                className="btn btn-ivory"
                onClick={() => onOpenShop('All', '')}
              >
                Shop Collection
              </button>
              <button
                type="button"
                className="btn btn-outline-light"
                onClick={() => onNavigate('about')}
              >
                Our Story
              </button>
            </div>
          </div>
        </div>
      </section>

      <div className="ticker" aria-label="Store highlights">
        <div className="ticker-inner">
          <span>{PRODUCTS.length} Curated Sunglasses</span>
          <span className="ticker-dot" aria-hidden="true">•</span>
          <span>Prices in KSh</span>
          <span className="ticker-dot" aria-hidden="true">•</span>
          <span>Actual Product Photos</span>
          <span className="ticker-dot" aria-hidden="true">•</span>
          <span>WhatsApp &amp; Local Checkout</span>
        </div>
      </div>

      <section className="section">
        <div className="container">
          <div className="section-heading">
            <div>
              <span className="eyebrow">Featured Edits</span>
              <h2>Silhouettes in Focus</h2>
            </div>
            <button
              type="button"
              className="link-btn"
              onClick={() => onOpenShop('Sunglasses', '')}
            >
              View All →
            </button>
          </div>

          <div className="edits-grid">
            {FEATURED_EDITS.map((edit) => (
              <button
                key={edit.id}
                type="button"
                className="edit-card"
                onClick={() => onOpenShop(edit.category, edit.searchFilter)}
              >
                <div className="edit-card-media">
                  <img src={edit.image} alt={edit.title} loading="lazy" />
                </div>
                <div className="edit-card-body">
                  <div className="edit-card-eyebrow">{edit.eyebrow}</div>
                  <h3 className="edit-card-title">{edit.title}</h3>
                  <p className="edit-card-desc">{edit.description}</p>
                </div>
              </button>
            ))}
          </div>
        </div>
      </section>

      <section className="section" style={{ paddingTop: 12 }}>
        <div className="container">
          <div className="section-heading">
            <div>
              <span className="eyebrow">New Arrivals</span>
              <h2>From the Sunglasses Archive</h2>
            </div>
            <button
              type="button"
              className="link-btn"
              onClick={() => onOpenShop('Sunglasses', '')}
            >
              Explore {PRODUCTS.length} Pieces →
            </button>
          </div>

          <div className="product-grid">
            {featuredProducts.map((product) => (
              <ProductCard
                key={product.id}
                product={product}
                isWishlisted={wishlist.includes(product.id)}
                onSelect={onSelectProduct}
                onToggleWishlist={onToggleWishlist}
              />
            ))}
          </div>
        </div>
      </section>

      <section className="section" style={{ paddingTop: 16, paddingBottom: 16 }}>
        <div className="container">
          <div className="promo-card">
            <span className="eyebrow" style={{ color: 'var(--sand)' }}>
              Nationwide Ordering
            </span>
            <h2>Order Simply Across Kenya</h2>
            <p>
              Delivery fee note: <strong>{STANDARD_DELIVERY_FEE_LABEL}</strong>. Add your favorite
              pieces to your cart to submit the customer checkout form or send your list directly on
              WhatsApp for quick confirmation in KSh.
            </p>
            <button
              type="button"
              className="btn btn-sand"
              onClick={() => onNavigate('contact')}
            >
              Ask About Delivery
            </button>
          </div>
        </div>
      </section>

      <section className="brand-intro">
        <span className="eyebrow">Sorella Kenya</span>
        <h2>Designed for Effortless Minimalism</h2>
        <p>
          Every item displayed in our store reflects genuine inventory photographed directly from
          our collection. Handbags, Jewellery, Watches, and Other Accessories will be published as
          soon as their photographs are uploaded.
        </p>
        <div className="short-rule" aria-hidden="true" />
        <p className="brand-quote">
          &ldquo;Warm neutrals, honest imagery, and considered eyewear curated in Nairobi.&rdquo;
        </p>
        <button
          type="button"
          className="btn btn-outline"
          onClick={() => onNavigate('about')}
        >
          Discover the Boutique
        </button>
      </section>
    </main>
  );
}
