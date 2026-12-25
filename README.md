# SORELLA KENYA — React Web Store

Responsive ecommerce website built with **React, JavaScript, HTML, CSS, and LocalStorage** — zero TypeScript, Kotlin, or Java inside the web codebase (`index.html`, `package.json`, `vite.config.js`, `src/`), reusing all 20 original uploaded product photographs in `public/images/product/sunglasses/`.

## Project Layout

- `index.html` — Web entrypoint (loads `Cormorant Garamond` and `DM Sans`)
- `package.json` & `vite.config.js` — Vite + React configuration (`publicDir: 'public'`)
- `src/` — React components, pages (`Home`, `Shop`, `About`, `Contact`), central KSh price file, LocalStorage helpers, WhatsApp helper, and minimalist CSS
- `public/images/product/sunglasses/` — All 20 original uploaded sunglasses photographs (untouched)

## Note on This Workspace

This AI Studio workspace was originally created from an **Android (Kotlin/Compose)** template, so legacy Android files (`app/`, `build.gradle.kts`, `settings.gradle.kts`, `gradle/`, `gradlew`, `debug.keystore*`) remain at the root and cannot be deleted here. This container's built-in preview also runs a Streaming Android Emulator rather than a web browser preview.

To run Sorella Kenya as a 100% pure website with AI Studio's live **web browser preview**, create a new **Web (React)** project in AI Studio and copy only:
`index.html`, `package.json`, `vite.config.js`, `src/`, and `public/`.

## Run Locally

```bash
npm install
npm run dev
```

To build for production:

```bash
npm run build
```

## Edit Prices (Kenyan Shillings)

Open `src/data/productPrices.js` and replace `null` with a number (for example, `1500` displays as `KSh 1,500`). Changes automatically update:

- Product cards
- Product detail modal
- Shopping cart subtotals & totals
- WhatsApp order messages & checkout summary

Delivery policy carried over from your previous edit:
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
- LocalStorage persistence for shopping cart, saved items, newsletter email, inquiries, and saved orders
- Both **Customer Checkout Form** and **WhatsApp Ordering**
