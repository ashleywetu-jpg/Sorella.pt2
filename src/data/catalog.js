import { SUNGLASSES_CATALOG, encodeImagePath } from './sunglassesCatalog';

export const STORE_INFO = {
  brand: 'SORELLA KENYA',
  tagline: 'Nairobi Boutique',
  email: 'hello@sorellakenya.com',
  phoneDisplay: '+254 700 412 890',
  whatsappNumber: '254785218491', // International format without '+'
  address: '14 Riverside Drive, Courtyard Suite 3, Westlands, Nairobi, Kenya',
  hours: 'Tue – Sat · 10:00 AM – 6:30 PM · Sunday by appointment',
};

export const ALL_CATEGORIES = [
  'All',
  'Sunglasses',
  'Handbags',
  'Jewellery',
  'Watches',
  'Other Accessories',
];

/**
 * Add future category arrays here as real photographs are uploaded:
 *   ...HANDBAGS_CATALOG,
 *   ...JEWELLERY_CATALOG,
 *   ...WATCHES_CATALOG,
 *   ...ACCESSORIES_CATALOG,
 */
export const PRODUCTS = [...SUNGLASSES_CATALOG];

/** Only returns categories containing at least one actual product. */
export const ACTIVE_CATEGORIES = ALL_CATEGORIES.filter(
  (category) => category === 'All' || PRODUCTS.some((p) => p.category === category)
);

export const HERO_IMAGE = encodeImagePath('Metal square frame rimless sunglasses.jpg');

export const FEATURED_EDITS = [
  {
    id: 'edit_rimless',
    eyebrow: 'EDIT 01',
    title: 'Rimless & Minimal',
    description: 'Clean geometric silhouettes with subtle metallic bridges and dark tinted lenses.',
    category: 'Sunglasses',
    searchFilter: 'rimless',
    image: encodeImagePath('Metal square frame rimless sunglasses.jpg'),
  },
  {
    id: 'edit_cateye',
    eyebrow: 'EDIT 02',
    title: 'Sculpted Cat-Eye',
    description: 'Pointed angular frames in gloss black, crimson red, and slender gold trim.',
    category: 'Sunglasses',
    searchFilter: 'cat-eye',
    image: encodeImagePath('Cat eye y2k.jpg'),
  },
  {
    id: 'edit_y2k',
    eyebrow: 'EDIT 03',
    title: 'Y2K & Shield',
    description: 'Curved wraparound frames, star-accent shields, and metallic silver silhouettes.',
    category: 'Sunglasses',
    searchFilter: 'y2k',
    image: encodeImagePath('grey y2k.jpg'),
  },
];

export const BRAND_PILLARS = [
  {
    index: '01',
    title: 'Curated Selection',
    description:
      'Every piece in our Nairobi boutique is hand-picked for distinctive shape, balanced proportion, and effortless daily wear.',
  },
  {
    index: '02',
    title: 'Honest Photography',
    description:
      'We showcase actual product photographs from our own inventory — what you see is genuinely what you receive.',
  },
  {
    index: '03',
    title: 'Timeless Minimalism',
    description:
      'Warm neutral aesthetics and considered statement accents designed to elevate any modern wardrobe.',
  },
];

export const FAQS = [
  {
    question: 'Do you offer nationwide delivery in Kenya?',
    answer:
      'Yes. Delivery cost depends on your location in Kenya. Share your town or estate during checkout or on WhatsApp and we will confirm exact delivery fees.',
  },
  {
    question: 'Why do some items show Price TBD?',
    answer:
      'Prices are updated centrally in Kenyan Shillings (KSh) as stock is confirmed. You can still add items to your cart and request confirmation via checkout or WhatsApp.',
  },
  {
    question: 'Which categories are launching next?',
    answer:
      'Sunglasses are available now. Handbags, Jewellery, Watches, and Other Accessories will appear automatically as new inventory photographs are added.',
  },
  {
    question: 'How do I order on WhatsApp?',
    answer:
      'Open any product or your shopping cart and tap Order via WhatsApp. Your selected items, product IDs, quantities, and delivery location will be pre-filled automatically.',
  },
];

export function getProductById(id) {
  return PRODUCTS.find((product) => product.id === id) ?? null;
}
