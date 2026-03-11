import { useState } from "react";

const API_URL = "http://localhost:8080/api/form/submit";

const styles = `
  @import url('https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,400;0,700;1,400&family=Inter:wght@300;400;500&display=swap');

  *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }

  body {
    font-family: 'Inter', sans-serif;
    background: #F4F1EC;
    min-height: 100vh;
    color: #1A1A1A;
  }

  .header {
    background: #1E2D2F;
    padding: 0 60px;
    height: 68px;
    display: flex;
    align-items: center;
    justify-content: space-between;
  }

  .logo-name {
    font-family: 'Playfair Display', serif;
    font-size: 18px;
    color: #FFFFFF;
    font-weight: 400;
    letter-spacing: 0.02em;
  }

  .logo-tag {
    font-size: 11px;
    color: rgba(255,255,255,0.45);
    letter-spacing: 0.12em;
    text-transform: uppercase;
    margin-top: 2px;
  }

  .header-tagline {
    font-family: 'Playfair Display', serif;
    font-size: 13px;
    font-style: italic;
    color: rgba(255,255,255,0.4);
  }

  .hero {
    background: #1E2D2F;
    padding: 72px 60px;
    text-align: center;
    border-bottom: 1px solid #2E4042;
  }

  .hero-eyebrow {
    font-size: 11px;
    letter-spacing: 0.22em;
    text-transform: uppercase;
    color: #8FAF9F;
    margin-bottom: 18px;
    font-weight: 400;
  }

  .hero-title {
    font-family: 'Playfair Display', serif;
    font-size: clamp(34px, 4.5vw, 56px);
    color: #FFFFFF;
    font-weight: 400;
    line-height: 1.2;
    margin-bottom: 14px;
  }

  .hero-title em {
    font-style: italic;
    color: #8FAF9F;
  }

  .hero-sub {
    font-size: 15px;
    color: rgba(255,255,255,0.45);
    font-weight: 300;
    letter-spacing: 0.02em;
  }

  .strip {
    background: #2E4042;
    padding: 14px 60px;
    display: flex;
    justify-content: center;
    gap: 48px;
  }

  .strip-item {
    font-size: 11px;
    letter-spacing: 0.12em;
    text-transform: uppercase;
    color: rgba(255,255,255,0.5);
    display: flex;
    align-items: center;
    gap: 8px;
  }

  .strip-dot {
    width: 4px; height: 4px;
    border-radius: 50%;
    background: #8FAF9F;
  }

  .main {
    max-width: 1060px;
    margin: 0 auto;
    padding: 64px 48px 80px;
    display: grid;
    grid-template-columns: 1fr 1.6fr;
    gap: 72px;
    align-items: start;
  }

  .sidebar-label {
    font-size: 10px;
    letter-spacing: 0.18em;
    text-transform: uppercase;
    color: #8FAF9F;
    font-weight: 500;
    margin-bottom: 14px;
  }

  .sidebar-title {
    font-family: 'Playfair Display', serif;
    font-size: 30px;
    color: #1E2D2F;
    font-weight: 400;
    line-height: 1.35;
    margin-bottom: 16px;
  }

  .divider {
    width: 36px; height: 2px;
    background: #8FAF9F;
    margin-bottom: 20px;
  }

  .sidebar-desc {
    font-size: 14px;
    color: #7A7A7A;
    line-height: 1.85;
    font-weight: 300;
    margin-bottom: 36px;
  }

  .service-list { display: flex; flex-direction: column; gap: 0; }

  .service-item {
    padding: 16px 0;
    border-bottom: 1px solid #E0DAD0;
    display: flex;
    gap: 16px;
    align-items: flex-start;
  }

  .service-item:first-child { border-top: 1px solid #E0DAD0; }

  .service-num {
    font-family: 'Playfair Display', serif;
    font-size: 13px;
    color: #8FAF9F;
    font-style: italic;
    flex-shrink: 0;
    padding-top: 1px;
  }

  .service-name {
    font-size: 13px;
    font-weight: 500;
    color: #1E2D2F;
    margin-bottom: 3px;
    letter-spacing: 0.02em;
  }

  .service-desc {
    font-size: 12px;
    color: #AAA;
    font-weight: 300;
    line-height: 1.5;
  }

  .form-card {
    background: #FFFFFF;
    padding: 44px 40px;
    border: 1px solid #E0DAD0;
    position: relative;
  }

  .form-card::before {
    content: '';
    position: absolute;
    top: 0; left: 0; right: 0;
    height: 2px;
    background: #1E2D2F;
  }

  .form-eyebrow {
    font-size: 10px;
    letter-spacing: 0.18em;
    text-transform: uppercase;
    color: #8FAF9F;
    font-weight: 500;
    margin-bottom: 8px;
  }

  .form-title {
    font-family: 'Playfair Display', serif;
    font-size: 26px;
    color: #1E2D2F;
    font-weight: 400;
    margin-bottom: 32px;
    line-height: 1.3;
  }

  .form-row {
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 24px;
    margin-bottom: 24px;
  }

  .field { display: flex; flex-direction: column; }
  .field-full { margin-bottom: 24px; }

  label {
    font-size: 10px;
    font-weight: 500;
    letter-spacing: 0.14em;
    text-transform: uppercase;
    color: #999;
    margin-bottom: 8px;
    display: block;
  }

  input, textarea {
    font-family: 'Inter', sans-serif;
    font-size: 14px;
    font-weight: 300;
    color: #1A1A1A;
    background: transparent;
    border: none;
    border-bottom: 1px solid #D5CFC4;
    padding: 10px 0;
    outline: none;
    width: 100%;
    transition: border-color 0.2s;
  }

  input:focus, textarea:focus { border-bottom-color: #1E2D2F; }
  input::placeholder, textarea::placeholder { color: #CCC; font-weight: 300; }
  textarea { resize: none; height: 84px; line-height: 1.7; }

  .submit-btn {
    width: 100%;
    margin-top: 10px;
    padding: 15px;
    background: #1E2D2F;
    border: none;
    cursor: pointer;
    font-family: 'Inter', sans-serif;
    font-size: 12px;
    font-weight: 500;
    letter-spacing: 0.14em;
    text-transform: uppercase;
    color: white;
    transition: background 0.2s;
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 10px;
  }

  .submit-btn:hover:not(:disabled) { background: #2E4042; }
  .submit-btn:disabled { background: #C5C0B8; cursor: not-allowed; }

  .spinner {
    width: 14px; height: 14px;
    border: 2px solid rgba(255,255,255,0.3);
    border-top-color: white;
    border-radius: 50%;
    animation: spin 0.7s linear infinite;
  }

  @keyframes spin { to { transform: rotate(360deg); } }

  .response-box {
    margin-top: 18px;
    padding: 16px 18px;
    border-left: 3px solid transparent;
    animation: fadeUp 0.3s ease forwards;
  }

  @keyframes fadeUp {
    from { opacity: 0; transform: translateY(5px); }
    to { opacity: 1; transform: translateY(0); }
  }

  .response-box.success { background: #F2F7F4; border-color: #8FAF9F; }
  .response-box.error { background: #FDF4F4; border-color: #C9897A; }

  .response-label {
    font-size: 10px;
    font-weight: 500;
    letter-spacing: 0.14em;
    text-transform: uppercase;
    margin-bottom: 5px;
  }

  .response-box.success .response-label { color: #4A8070; }
  .response-box.error .response-label { color: #A0523F; }

  .response-msg { font-size: 13px; color: #555; line-height: 1.5; font-weight: 300; }
  .response-detail { font-size: 11px; color: #aaa; margin-top: 4px; }

  .footer {
    background: #1E2D2F;
    padding: 24px 60px;
    display: flex;
    align-items: center;
    justify-content: space-between;
  }

  .footer-name {
    font-family: 'Playfair Display', serif;
    font-size: 13px;
    color: rgba(255,255,255,0.35);
    font-style: italic;
  }

  .footer-copy {
    font-size: 11px;
    color: rgba(255,255,255,0.2);
    letter-spacing: 0.08em;
  }

  @media (max-width: 760px) {
    .header { padding: 0 24px; }
    .header-tagline { display: none; }
    .hero { padding: 48px 24px; }
    .strip { padding: 14px 24px; gap: 24px; flex-wrap: wrap; }
    .main { grid-template-columns: 1fr; padding: 40px 24px; gap: 40px; }
    .form-row { grid-template-columns: 1fr; }
    .form-card { padding: 32px 24px; }
    .footer { padding: 20px 24px; flex-direction: column; gap: 6px; text-align: center; }
  }
`;

export default function FormApp() {
  const [form, setForm] = useState({
    nombre: "", email: "", telefono: "", asunto: "", mensaje: ""
  });
  const [loading, setLoading] = useState(false);
  const [response, setResponse] = useState(null);

  const handleChange = (e) => {
    setForm(prev => ({ ...prev, [e.target.name]: e.target.value }));
    if (response) setResponse(null);
  };

  const handleSubmit = async () => {
    setLoading(true);
    setResponse(null);
    try {
      const res = await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(form),
      });
      const data = await res.json();
      setResponse({ ok: data.success, message: data.message, detail: data.processedData });
      if (data.success) setForm({ nombre: "", email: "", telefono: "", asunto: "", mensaje: "" });
    } catch (err) {
      setResponse({
        ok: false,
        message: "No se pudo conectar con el servidor.",
        detail: "Verifica que el backend esté corriendo en http://localhost:8080"
      });
    } finally {
      setLoading(false);
    }
  };

  const isDisabled = loading || !form.nombre || !form.email || !form.mensaje;

  return (
    <>
      <style dangerouslySetInnerHTML={{ __html: styles }} />

      <header className="header">
        <div>
          <div className="logo-name">Dr. Juan Pablo Buenrostro</div>
          <div className="logo-tag">Psicólogo Clínico</div>
        </div>
        <div className="header-tagline">"El buen rostro de tus problemas personales"</div>
      </header>

      <section className="hero">
        <div className="hero-eyebrow">Psicología Clínica · Consulta Presencial y en Línea</div>
        <h1 className="hero-title">
          Un espacio de escucha<br /><em>profesional y confidencial.</em>
        </h1>
        <p className="hero-sub">Agenda tu consulta y da el primer paso.</p>
      </section>

      <div className="strip">
        <div className="strip-item"><div className="strip-dot" />Atención personalizada</div>
        <div className="strip-item"><div className="strip-dot" />Sesiones presenciales y en línea</div>
        <div className="strip-item"><div className="strip-dot" />Confidencialidad garantizada</div>
      </div>

      <main className="main">
        <aside>
          <div className="sidebar-label">Servicios</div>
          <h2 className="sidebar-title">¿En qué podemos ayudarte?</h2>
          <div className="divider" />
          <p className="sidebar-desc">
            Cada persona merece un espacio seguro para ser escuchada. Contáctanos y con gusto te orientamos sobre el proceso de consulta.
          </p>
          <div className="service-list">
            <div className="service-item">
              <span className="service-num">01</span>
              <div>
                <div className="service-name">Terapia Individual</div>
                <div className="service-desc">Ansiedad, depresión, autoestima y desarrollo personal.</div>
              </div>
            </div>
            <div className="service-item">
              <span className="service-num">02</span>
              <div>
                <div className="service-name">Terapia de Pareja</div>
                <div className="service-desc">Comunicación, manejo de conflictos y reconexión emocional.</div>
              </div>
            </div>
            <div className="service-item">
              <span className="service-num">03</span>
              <div>
                <div className="service-name">Orientación Familiar</div>
                <div className="service-desc">Dinámicas familiares, crianza y establecimiento de límites.</div>
              </div>
            </div>
          </div>
        </aside>

        <div className="form-card">
          <div className="form-eyebrow">Formulario de contacto</div>
          <h3 className="form-title">Escríbenos, estamos para ayudarte</h3>

          <div className="form-row">
            <div className="field">
              <label htmlFor="nombre">Nombre completo</label>
              <input id="nombre" name="nombre" type="text"
                placeholder="Tu nombre completo"
                value={form.nombre} onChange={handleChange} />
            </div>
            <div className="field">
              <label htmlFor="email">Correo electrónico</label>
              <input id="email" name="email" type="email"
                placeholder="tu@correo.com"
                value={form.email} onChange={handleChange} />
            </div>
          </div>

          <div className="form-row">
            <div className="field">
              <label htmlFor="telefono">Teléfono</label>
              <input id="telefono" name="telefono" type="tel"
                placeholder="55 1234 5678"
                value={form.telefono} onChange={handleChange} />
            </div>
            <div className="field">
              <label htmlFor="asunto">Asunto</label>
              <input id="asunto" name="asunto" type="text"
                placeholder="Motivo de consulta"
                value={form.asunto} onChange={handleChange} />
            </div>
          </div>

          <div className="field-full">
            <label htmlFor="mensaje">Mensaje</label>
            <textarea id="mensaje" name="mensaje"
              placeholder="Escribe tu mensaje aquí..."
              value={form.mensaje} onChange={handleChange} />
          </div>

          <button className="submit-btn" onClick={handleSubmit} disabled={isDisabled}>
            {loading
              ? <><div className="spinner" /> Enviando...</>
              : <>Enviar mensaje</>
            }
          </button>

          {response && (
            <div className={`response-box ${response.ok ? "success" : "error"}`}>
              <div className="response-label">{response.ok ? "Mensaje enviado" : "Error"}</div>
              <div className="response-msg">{response.message}</div>
              {response.detail && <div className="response-detail">{response.detail}</div>}
            </div>
          )}
        </div>
      </main>

      <footer className="footer">
        <span className="footer-name">Dr. Juan Pablo Buenrostro — Psicólogo Clínico</span>
        <span className="footer-copy">© 2026 · Proyecto Escolar</span>
      </footer>
    </>
  );
}