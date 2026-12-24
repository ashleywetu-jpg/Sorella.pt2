import { useState } from 'react';
import { FAQS, STORE_INFO } from '../data/catalog';
import { STANDARD_DELIVERY_FEE_LABEL } from '../data/productPrices';

export default function ContactPage({ onNotify }) {
  const [form, setForm] = useState({ name: '', email: '', subject: '', message: '' });
  const [errors, setErrors] = useState({});
  const [submitted, setSubmitted] = useState(false);
  const [openFaq, setOpenFaq] = useState(0);

  const handleSubmit = (e) => {
    e.preventDefault();
    const nextErrors = {};
    if (!form.name.trim()) nextErrors.name = 'Please enter your name.';
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email.trim())) {
      nextErrors.email = 'Please enter a valid email address.';
    }
    if (!form.message.trim()) nextErrors.message = 'Please enter your message.';
    setErrors(nextErrors);
    if (Object.keys(nextErrors).length > 0) return;

    try {
      const existing = JSON.parse(window.localStorage.getItem('sorella_kenya_inquiries_v1') || '[]');
      existing.unshift({ ...form, createdAt: new Date().toISOString() });
      window.localStorage.setItem('sorella_kenya_inquiries_v1', JSON.stringify(existing));
    } catch {
      // Ignore storage failures
    }

    setSubmitted(true);
    setForm({ name: '', email: '', subject: '', message: '' });
    onNotify('Inquiry saved locally. You can also reach us on WhatsApp for the fastest reply.');
  };

  return (
    <main className="container" style={{ paddingBottom: 72 }}>
      <header className="page-header">
        <span className="eyebrow">Contact</span>
        <h1>Get in Touch</h1>
        <p>
          Questions on frame pricing, availability, or delivery? Delivery note:{' '}
          <strong>{STANDARD_DELIVERY_FEE_LABEL}</strong>.
        </p>
      </header>

      <div className="contact-grid">
        <div>
          <a className="contact-card" href={`mailto:${STORE_INFO.email}`}>
            <span className="contact-card-label">Email</span>
            <span>{STORE_INFO.email}</span>
          </a>

          <a className="contact-card" href={`tel:${STORE_INFO.phoneDisplay.replace(/\s+/g, '')}`}>
            <span className="contact-card-label">Phone</span>
            <span>{STORE_INFO.phoneDisplay}</span>
          </a>

          <a
            className="contact-card"
            href={`https://wa.me/${STORE_INFO.whatsappNumber}`}
            target="_blank"
            rel="noopener noreferrer"
          >
            <span className="contact-card-label">WhatsApp Studio</span>
            <span style={{ color: 'var(--whatsapp)', fontWeight: 500 }}>
              Chat directly on WhatsApp →
            </span>
          </a>

          <div className="contact-card">
            <span className="contact-card-label">Studio Address</span>
            <span>{STORE_INFO.address}</span>
            <span style={{ color: 'var(--stone)', fontSize: '0.84rem' }}>{STORE_INFO.hours}</span>
          </div>
        </div>

        <div className="surface-box" style={{ marginTop: 0 }}>
          <h2 className="serif" style={{ fontSize: '1.65rem', fontWeight: 500, margin: '0 0 14px' }}>
            Send a Message
          </h2>
          {submitted ? (
            <div>
              <p style={{ color: 'var(--stone)', margin: '0 0 16px' }}>
                Thank you for reaching out. Your message has been recorded in this browser. For an
                immediate response on pricing or delivery, message us on WhatsApp.
              </p>
              <a
                href={`https://wa.me/${STORE_INFO.whatsappNumber}`}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-whatsapp btn-full"
                style={{ marginBottom: 10 }}
              >
                Open WhatsApp Studio
              </a>
              <button
                type="button"
                className="btn btn-outline btn-full"
                onClick={() => setSubmitted(false)}
              >
                Send Another Inquiry
              </button>
            </div>
          ) : (
            <form onSubmit={handleSubmit} noValidate>
              <div className="form-field">
                <label htmlFor="contact-name">Full Name</label>
                <input
                  id="contact-name"
                  className="input"
                  value={form.name}
                  onChange={(e) => setForm({ ...form, name: e.target.value })}
                  placeholder="Your name"
                />
                {errors.name && <div className="form-error">{errors.name}</div>}
              </div>

              <div className="form-field">
                <label htmlFor="contact-email">Email Address</label>
                <input
                  id="contact-email"
                  type="email"
                  className="input"
                  value={form.email}
                  onChange={(e) => setForm({ ...form, email: e.target.value })}
                  placeholder="you@example.com"
                />
                {errors.email && <div className="form-error">{errors.email}</div>}
              </div>

              <div className="form-field">
                <label htmlFor="contact-subject">Subject (Optional)</label>
                <input
                  id="contact-subject"
                  className="input"
                  value={form.subject}
                  onChange={(e) => setForm({ ...form, subject: e.target.value })}
                  placeholder="Price inquiry, delivery fee, or styling"
                />
              </div>

              <div className="form-field">
                <label htmlFor="contact-message">Message</label>
                <textarea
                  id="contact-message"
                  className="input textarea"
                  value={form.message}
                  onChange={(e) => setForm({ ...form, message: e.target.value })}
                  placeholder="Tell us which piece or location you are inquiring about..."
                />
                {errors.message && <div className="form-error">{errors.message}</div>}
              </div>

              <button type="submit" className="btn btn-primary btn-full">
                Submit Inquiry
              </button>
            </form>
          )}
        </div>
      </div>

      <section style={{ marginTop: 56 }}>
        <span className="eyebrow">Information</span>
        <h2 className="serif" style={{ fontSize: '2rem', fontWeight: 500, margin: '8px 0 18px' }}>
          Frequently Asked Questions
        </h2>
        {FAQS.map((faq, index) => {
          const isOpen = openFaq === index;
          return (
            <div className="faq-item" key={faq.question}>
              <button
                type="button"
                className="faq-trigger"
                aria-expanded={isOpen}
                onClick={() => setOpenFaq(isOpen ? -1 : index)}
              >
                <span>{faq.question}</span>
                <span aria-hidden="true">{isOpen ? '−' : '+'}</span>
              </button>
              {isOpen && <p className="faq-answer">{faq.answer}</p>}
            </div>
          );
        })}
      </section>
    </main>
  );
}
