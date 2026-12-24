import { BRAND_PILLARS, HERO_IMAGE, STORE_INFO } from '../data/catalog';

export default function AboutPage({ onNavigate }) {
  return (
    <main className="container" style={{ paddingBottom: 72 }}>
      <header className="page-header">
        <span className="eyebrow">Our Story</span>
        <h1>Sorella Kenya</h1>
        <p className="serif" style={{ fontSize: '1.4rem', fontStyle: 'italic', marginTop: 8 }}>
          A calm, intentional fashion boutique built around real inventory and timeless warmth.
        </p>
      </header>

      <img
        src={HERO_IMAGE}
        alt="Sorella Kenya sunglasses aesthetic"
        className="about-hero-img"
      />

      <p style={{ maxWidth: 680, color: 'var(--stone)', fontSize: '1rem', marginBottom: 32 }}>
        Founded in Nairobi, Sorella Kenya curates distinctive everyday accessories with a restrained
        editorial point of view. Every product card in this store uses genuine uploaded photographs
        so customers see exact shapes, finishes, and lens tints before ordering. Prices are managed
        centrally in Kenyan Shillings (KSh) and clearly marked when pending confirmation.
      </p>

      <section aria-label="Brand pillars">
        {BRAND_PILLARS.map((pillar) => (
          <div className="pillar-row" key={pillar.index}>
            <span className="pillar-index">{pillar.index}</span>
            <div>
              <h3>{pillar.title}</h3>
              <p>{pillar.description}</p>
            </div>
          </div>
        ))}
      </section>

      <section className="surface-box">
        <span className="eyebrow">Visit the Studio</span>
        <h2 className="serif" style={{ fontSize: '1.9rem', fontWeight: 500, margin: '8px 0 8px' }}>
          Westlands, Nairobi
        </h2>
        <p style={{ margin: '0 0 6px', color: 'var(--charcoal)' }}>{STORE_INFO.address}</p>
        <p style={{ margin: '0 0 20px', color: 'var(--stone)', fontSize: '0.92rem' }}>
          {STORE_INFO.hours}
        </p>
        <button
          type="button"
          className="btn btn-primary"
          onClick={() => onNavigate('contact')}
        >
          Contact the Boutique
        </button>
      </section>
    </main>
  );
}
