import { useEffect, useState } from 'react';
import CartDrawer from './components/CartDrawer';
import Footer from './components/Footer';
import Header from './components/Header';
import ProductModal from './components/ProductModal';
import { getProductById } from './data/catalog';
import AboutPage from './pages/AboutPage';
import ContactPage from './pages/ContactPage';
import HomePage from './pages/HomePage';
import ShopPage from './pages/ShopPage';
import { storage } from './utils/storage';

function sanitizeCart(rawCart) {
  if (!Array.isArray(rawCart)) return [];
  return rawCart
    .filter((item) => item && getProductById(item.productId) !== null && item.quantity > 0)
    .map((item) => ({ productId: item.productId, quantity: Math.max(1, Number(item.quantity) || 1) }));
}

function sanitizeWishlist(rawList) {
  if (!Array.isArray(rawList)) return [];
  return rawList.filter((id) => getProductById(id) !== null);
}

export default function App() {
  const [currentPage, setCurrentPage] = useState('home');
  const [selectedCategory, setSelectedCategory] = useState('All');
  const [showSavedOnly, setShowSavedOnly] = useState(false);
  const [searchQuery, setSearchQuery] = useState('');
  const [selectedProduct, setSelectedProduct] = useState(null);
  const [isCartOpen, setIsCartOpen] = useState(false);

  const [cart, setCart] = useState(() => sanitizeCart(storage.getCart()));
  const [wishlist, setWishlist] = useState(() => sanitizeWishlist(storage.getWishlist()));
  const [newsletterEmail, setNewsletterEmail] = useState(() => storage.getNewsletterEmail());
  const [toast, setToast] = useState('');

  useEffect(() => {
    storage.saveCart(cart);
  }, [cart]);

  useEffect(() => {
    storage.saveWishlist(wishlist);
  }, [wishlist]);

  useEffect(() => {
    if (!toast) return undefined;
    const timer = window.setTimeout(() => setToast(''), 2800);
    return () => window.clearTimeout(timer);
  }, [toast]);

  const navigate = (page) => {
    setCurrentPage(page);
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  const openShop = (category = 'All', query = '') => {
    setShowSavedOnly(false);
    setSelectedCategory(category);
    setSearchQuery(query);
    navigate('shop');
  };

  const handleOpenSearch = () => {
    setShowSavedOnly(false);
    navigate('shop');
  };

  const handleAddToCart = (product) => {
    setCart((prev) => {
      const existing = prev.find((item) => item.productId === product.id);
      if (existing) {
        return prev.map((item) =>
          item.productId === product.id ? { ...item, quantity: item.quantity + 1 } : item
        );
      }
      return [...prev, { productId: product.id, quantity: 1 }];
    });
    setSelectedProduct(null);
    setIsCartOpen(true);
    setToast(`${product.name} added to cart.`);
  };

  const handleUpdateQty = (productId, delta) => {
    setCart((prev) =>
      prev
        .map((item) =>
          item.productId === productId ? { ...item, quantity: item.quantity + delta } : item
        )
        .filter((item) => item.quantity > 0)
    );
  };

  const handleRemoveItem = (productId) => {
    setCart((prev) => prev.filter((item) => item.productId !== productId));
  };

  const handleClearCart = () => {
    setCart([]);
    setToast('Cart cleared.');
  };

  const handleCompleteOrder = (orderRecord) => {
    storage.saveOrder(orderRecord);
    setCart([]);
    setToast(`Order ${orderRecord.id} saved locally.`);
  };

  const handleToggleWishlist = (product) => {
    setWishlist((prev) => {
      const exists = prev.includes(product.id);
      setToast(exists ? 'Removed from saved pieces.' : `Saved ${product.name}.`);
      return exists ? prev.filter((id) => id !== product.id) : [...prev, product.id];
    });
  };

  const handleSubscribe = (email) => {
    storage.saveNewsletterEmail(email);
    setNewsletterEmail(email);
    setToast('Subscribed to the Sorella Kenya journal.');
  };

  const bagCount = cart.reduce((sum, item) => sum + item.quantity, 0);

  return (
    <div className="sorella-app">
      <Header
        currentPage={currentPage}
        bagCount={bagCount}
        onNavigate={navigate}
        onOpenSearch={handleOpenSearch}
        onOpenCart={() => setIsCartOpen(true)}
      />

      {currentPage === 'home' && (
        <HomePage
          wishlist={wishlist}
          onNavigate={navigate}
          onOpenShop={openShop}
          onSelectProduct={setSelectedProduct}
          onToggleWishlist={handleToggleWishlist}
        />
      )}

      {currentPage === 'shop' && (
        <ShopPage
          selectedCategory={selectedCategory}
          showSavedOnly={showSavedOnly}
          searchQuery={searchQuery}
          wishlist={wishlist}
          onSelectCategory={(category) => {
            setShowSavedOnly(false);
            setSelectedCategory(category);
          }}
          onToggleSavedOnly={() => setShowSavedOnly((prev) => !prev)}
          onSearchChange={setSearchQuery}
          onResetFilters={() => {
            setShowSavedOnly(false);
            setSelectedCategory('All');
            setSearchQuery('');
          }}
          onSelectProduct={setSelectedProduct}
          onToggleWishlist={handleToggleWishlist}
        />
      )}

      {currentPage === 'about' && <AboutPage onNavigate={navigate} />}

      {currentPage === 'contact' && <ContactPage onNotify={setToast} />}

      <Footer
        subscribedEmail={newsletterEmail}
        onSubscribe={handleSubscribe}
        onNavigate={navigate}
      />

      <ProductModal
        product={selectedProduct}
        isWishlisted={selectedProduct ? wishlist.includes(selectedProduct.id) : false}
        onClose={() => setSelectedProduct(null)}
        onAddToCart={handleAddToCart}
        onToggleWishlist={handleToggleWishlist}
      />

      <CartDrawer
        isOpen={isCartOpen}
        cart={cart}
        onClose={() => setIsCartOpen(false)}
        onUpdateQty={handleUpdateQty}
        onRemoveItem={handleRemoveItem}
        onClearCart={handleClearCart}
        onExploreShop={() => openShop('All', '')}
        onCompleteOrder={handleCompleteOrder}
      />

      {toast && (
        <div className="toast" role="status" aria-live="polite">
          {toast}
        </div>
      )}
    </div>
  );
}
