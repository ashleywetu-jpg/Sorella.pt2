import { useState } from 'react';
import { STORE_INFO } from '../data/catalog';

export default function Footer({ subscribedEmail, onSubscribe, onNavigate }) {
  const [email, setEmail] = useState('');
  const [error, setError] = useState('');

  const handleSubmit = (e) => {
    e.preventDefault();
    const cleaned = email.trim();
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(cleaned)) {
      setError('Please enter a valid email address.');
      return;
    }
    setError('');
    onSubscribe(cleaned);
    setEmail('');
  };

  return (
    <footer className="site-footer">
      <div className="container">
        <div className="footer-grid">
          <div>
            <div className="brand-wordmark" style={{ fontSize: '1.35rem', color: 'var(--ivory)' }}>
              {STORE_INFO.brand}
            </div>
            <p style={{ color: '#cbbfa9', fontSize: '0.88rem', margin: '8px 0 18px' }}>
              {STORE_INFO.address}
            </p>
            <h4 className="footer-heading">Join the Private List</h4>
            <p style={{ color: '#c0b6a6', fontSize: '0.84rem', margin: 0 }}>
              Early access to sunglasses drops, handbags, jewellery, watches, and Nairobi previews.
            </p>
            {subscribedEmail ? (
              <div
                style={{
                  marginTop: 12,
                  padding: '12px 14px',
                  border: '1px solid var(--sand)',
                  borderRadius: 3,
                  backgroundColor: '#312c26',
                  fontSize: '0.85rem',
                }}
              >
                Welcome to the Sorella Kenya journal — <span style={{ color: 'var(--sand)' }}>{subscribedEmail}</span>
              </div>
            ) : (
              <form className="footer-newsletter-form" onSubmit={handleSubmit}>
                <input
                  type="email"
                  className="footer-input"
                  placeholder="Email address"
                  value={email}
                  onChange={(e) => {
                    setEmail(e.target.value);
                    setError('');
                  }}
                />
                <button type="submit" className="btn btn-sand">
                  Subscribe
                </button>
              </form>
            )}
            {error && <div className="form-error" style={{ color: '#e09f8e' }}>{error}</div>}
          </div>

          <div>
            <h4 className="footer-heading">Explore</h4>
            <div className="footer-links">
              <button type="button" className="footer-link" onClick={() => onNavigate('home')}>Home</button>
              <button type="button" className="footer-link" onClick={() => onNavigate('shop')}>Shop</button>
              <button type="button" className="footer-link" onClick={() => onNavigate('about')}>About</button>
              <button type="button" className="footer-link" onClick={() => onNavigate('contact')}>Contact</button>
            </div>
          </div>

          <div>
            <h4 className="footer-heading">Contact &amp; Social</h4>
            <div className="footer-links">
              <a className="footer-link" href={`mailto:${STORE_INFO.email}`}>{STORE_INFO.email}</a>
              <a className="footer-link" href={`tel:${STORE_INFO.phoneDisplay.replace(/\s+/g, '')}`}>
                {STORE_INFO.phoneDisplay}
              </a>
              <a
                className="footer-link"
                href={`https://wa.me/${STORE_INFO.whatsappNumber}`}
                target="_blank"
                rel="noopener noreferrer"
              >
                WhatsApp Studio
              </a>
              <div style={{ display: 'flex', gap: 14, marginTop: 8 }}>
                <a className="footer-link" href="https://www.instagram.com/" target="_blank" rel="noopener noreferrer">
                  Instagram
                </a>
                <a className="footer-link" href="https://www.pinterest.com/" target="_blank" rel="noopener noreferrer">
                  Pinterest
                </a>
                <a className="footer-link" href="https://www.tiktok.com/" target="_blank" rel="noopener noreferrer">
                  TikTok
                </a>
              </div>
            </div>
          </div>
        </div>

        <div className="footer-bottom">© 2026 Sorella Kenya. Curated in Nairobi.</div>
      </div>
    </footer>
  );
}
