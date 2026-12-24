const KEYS = {
  CART: 'sorella_kenya_cart_v1',
  WISHLIST: 'sorella_kenya_wishlist_v1',
  NEWSLETTER: 'sorella_kenya_newsletter_v1',
  ORDERS: 'sorella_kenya_orders_v1',
};

function readJson(key, fallback) {
  try {
    const raw = window.localStorage.getItem(key);
    return raw ? JSON.parse(raw) : fallback;
  } catch {
    return fallback;
  }
}

function writeJson(key, value) {
  try {
    window.localStorage.setItem(key, JSON.stringify(value));
  } catch {
    // Ignore storage quota or privacy-mode errors gracefully
  }
}

export const storage = {
  getCart: () => readJson(KEYS.CART, []),
  saveCart: (cart) => writeJson(KEYS.CART, cart),

  getWishlist: () => readJson(KEYS.WISHLIST, []),
  saveWishlist: (ids) => writeJson(KEYS.WISHLIST, ids),

  getNewsletterEmail: () => {
    try {
      return window.localStorage.getItem(KEYS.NEWSLETTER) || '';
    } catch {
      return '';
    }
  },
  saveNewsletterEmail: (email) => {
    try {
      window.localStorage.setItem(KEYS.NEWSLETTER, email.trim());
    } catch {
      // Ignore
    }
  },

  getOrders: () => readJson(KEYS.ORDERS, []),
  saveOrder: (order) => {
    const orders = readJson(KEYS.ORDERS, []);
    orders.unshift(order);
    writeJson(KEYS.ORDERS, orders);
  },
};
