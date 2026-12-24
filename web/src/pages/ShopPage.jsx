import ProductCard from '../components/ProductCard';
import { ACTIVE_CATEGORIES, PRODUCTS } from '../data/catalog';

export default function ShopPage({
  selectedCategory,
  showSavedOnly,
  searchQuery,
  wishlist,
  onSelectCategory,
  onToggleSavedOnly,
  onSearchChange,
  onResetFilters,
  onSelectProduct,
  onToggleWishlist,
}) {
  const normalizedQuery = searchQuery.trim().toLowerCase();

  const filteredProducts = PRODUCTS.filter((product) => {
    if (showSavedOnly && !wishlist.includes(product.id)) return false;
    if (!showSavedOnly && selectedCategory !== 'All' && product.category !== selectedCategory) {
      return false;
    }
    if (!normalizedQuery) return true;
    const haystack = [
      product.name,
      product.subtitle,
      product.colorName,
      product.description,
      product.category,
      product.id,
    ]
      .join(' ')
      .toLowerCase();
    return haystack.includes(normalizedQuery);
  });

  return (
    <main className="container" style={{ paddingBottom: 72 }}>
      <header className="page-header">
        <span className="eyebrow">Catalogue</span>
        <h1>{showSavedOnly ? 'Saved Pieces' : selectedCategory === 'All' ? 'Shop Collection' : selectedCategory}</h1>
        <p>
          Browse genuine photographed inventory in Kenyan Shillings (KSh). Additional categories
          appear automatically once their product photographs are added.
        </p>

        <div className="search-row">
          <input
            type="search"
            className="input"
            value={searchQuery}
            onChange={(e) => onSearchChange(e.target.value)}
            placeholder="Search by style, frame color, rimless, cat-eye, Y2K..."
            aria-label="Search products"
          />
        </div>

        <div className="filter-bar" role="tablist" aria-label="Product categories">
          {ACTIVE_CATEGORIES.map((category) => (
            <button
              key={category}
              type="button"
              role="tab"
              aria-selected={!showSavedOnly && selectedCategory === category}
              className={`filter-pill ${!showSavedOnly && selectedCategory === category ? 'active' : ''}`}
              onClick={() => onSelectCategory(category)}
            >
              {category}
            </button>
          ))}
          <button
            type="button"
            role="tab"
            aria-selected={showSavedOnly}
            className={`filter-pill ${showSavedOnly ? 'active' : ''}`}
            onClick={onToggleSavedOnly}
          >
            Saved ({wishlist.length})
          </button>
        </div>
      </header>

      <div className="results-meta">
        Showing {filteredProducts.length} {filteredProducts.length === 1 ? 'piece' : 'pieces'}
        {normalizedQuery ? ` matching “${searchQuery.trim()}”` : ''}
      </div>

      {filteredProducts.length === 0 ? (
        <div className="empty-state surface-box">
          <h3>No matching pieces found</h3>
          <p>
            {showSavedOnly
              ? 'Tap the heart icon on any frame to save it here for later.'
              : 'Try clearing your search or switching back to all available pieces.'}
          </p>
          <button
            type="button"
            className="btn btn-primary"
            style={{ marginTop: 14 }}
            onClick={onResetFilters}
          >
            Reset Filters
          </button>
        </div>
      ) : (
        <div className="product-grid">
          {filteredProducts.map((product) => (
            <ProductCard
              key={product.id}
              product={product}
              isWishlisted={wishlist.includes(product.id)}
              onSelect={onSelectProduct}
              onToggleWishlist={onToggleWishlist}
            />
          ))}
        </div>
      )}
    </main>
  );
}
