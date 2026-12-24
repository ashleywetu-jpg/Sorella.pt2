# SORELLA KENYA — React Web Store

Responsive ecommerce website built with **React, JavaScript, HTML, CSS, and LocalStorage** — zero Kotlin inside this folder, and directly reusing the original uploaded product photographs in `../public/images/product/sunglasses/`.

## Why this sits in `/web/`

This AI Studio workspace was created using the **Android (Kotlin/Compose)** template, whose built-in preview is a **Streaming Android Emulator**. Rather than deleting or breaking the existing workspace configuration, the complete React website lives here in `/web/`.

To preview in a native AI Studio **Web (React)** browser preview, create a new React/Web project in AI Studio and copy both `web/` (as the project root) and `public/`.

## Run Locally

```bash
cd web
npm install
npm run dev
```

To build for production:

```bash
cd web
npm run build
```

## Edit Prices (Kenyan Shillings)

Open `src/data/productPrices.js` and replace `null` with a number (for example, `1500` displays as `KSh 1,500`). Changes automatically update:

- Product cards
- Product detail modal
- Shopping cart subtotals & totals
- WhatsApp order messages & checkout summary

Delivery policy currently mirrored from your previous edit:
- `FREE_DELIVERY_THRESHOLD_KSH = 300`
- `STANDARD_DELIVERY_FEE_LABEL = 'It depends with your location'`

## Add More Categories Later

1. Upload real product photos into `public/images/product/<category>/` (for example `handbags/`, `jewellery/`, `watches/`, `accessories/`).
2. Add their entries and prices in `src/data/productPrices.js` and `src/data/catalog.js`.
3. Categories only appear in the Shop filter bar once they contain at least one actual product.

## Features Included

- Minimalist Sorella Kenya editorial design (`#F5F0E8` Warm Ivory, `#292622` Charcoal, `#B99B79` Sand, Cormorant Garamond + DM Sans)
- Responsive desktop, tablet, and mobile layouts with mobile menu drawer
- Home, Shop, About, and Contact pages
- All 20 uploaded sunglasses photographs untouched (`sun_01` – `sun_20`)
- LocalStorage persistence for shopping cart, wishlist, newsletter email, inquiries, and saved orders
- Both **Customer Checkout Form** and **WhatsApp Ordering**
