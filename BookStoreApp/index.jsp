<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>BookShop</title>
    <style>
        :root {
            --bg: #ecf3ff;
            --panel: rgba(255, 255, 255, 0.92);
            --ink: #13254f;
            --muted: #5f6f8f;
            --primary: #1f3c88;
            --primary-soft: #dfe9ff;
            --accent: #0f766e;
            --line: rgba(31, 60, 136, 0.12);
        }

        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            min-height: 100vh;
            font-family: "Segoe UI", Tahoma, sans-serif;
            color: var(--ink);
            background:
                radial-gradient(circle at top left, rgba(163, 191, 255, 0.38), transparent 28%),
                radial-gradient(circle at bottom right, rgba(28, 160, 154, 0.22), transparent 25%),
                linear-gradient(180deg, #f7faff 0%, var(--bg) 100%);
        }

        .shell {
            width: min(1100px, calc(100% - 32px));
            margin: 0 auto;
            padding: 40px 0 56px;
        }

        .hero {
            display: grid;
            grid-template-columns: 1.15fr 0.85fr;
            gap: 24px;
            align-items: stretch;
        }

        .panel {
            background: var(--panel);
            border: 1px solid var(--line);
            border-radius: 28px;
            box-shadow: 0 18px 55px rgba(31, 60, 136, 0.12);
            backdrop-filter: blur(10px);
        }

        .intro {
            padding: 42px;
        }

        .eyebrow {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            padding: 8px 12px;
            border-radius: 999px;
            background: var(--primary-soft);
            color: var(--primary);
            font-size: 0.88rem;
            font-weight: 700;
            letter-spacing: 0.03em;
            text-transform: uppercase;
        }

        h1 {
            margin: 18px 0 16px;
            font-size: clamp(2.3rem, 5vw, 4.4rem);
            line-height: 0.98;
        }

        .lead {
            margin: 0;
            max-width: 620px;
            color: var(--muted);
            font-size: 1.05rem;
            line-height: 1.7;
        }

        .actions {
            display: flex;
            gap: 14px;
            flex-wrap: wrap;
            margin-top: 28px;
        }

        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 14px 20px;
            border-radius: 14px;
            text-decoration: none;
            font-weight: 700;
            transition: transform 0.2s ease, box-shadow 0.2s ease, background 0.2s ease;
        }

        .btn:hover {
            transform: translateY(-2px);
        }

        .btn-primary {
            color: #ffffff;
            background: linear-gradient(135deg, #1f3c88 0%, #335dbd 100%);
            box-shadow: 0 14px 32px rgba(31, 60, 136, 0.28);
        }

        .btn-secondary {
            color: var(--primary);
            background: #ffffff;
            border: 1px solid rgba(31, 60, 136, 0.14);
        }

        .feature-panel {
            padding: 28px;
            display: grid;
            gap: 14px;
        }

        .feature-card {
            padding: 18px;
            border-radius: 18px;
            background: linear-gradient(135deg, rgba(255,255,255,0.95), rgba(230,239,255,0.9));
            border: 1px solid rgba(31, 60, 136, 0.1);
        }

        .feature-card strong {
            display: block;
            margin-bottom: 6px;
            font-size: 1rem;
            color: var(--primary);
        }

        .feature-card span {
            color: var(--muted);
            line-height: 1.6;
            font-size: 0.95rem;
        }

        @media (max-width: 860px) {
            .hero {
                grid-template-columns: 1fr;
            }

            .intro {
                padding: 30px 24px;
            }
        }
    </style>
</head>
<body>
    <main class="shell">
        <section class="hero">
            <article class="panel intro">
                <span class="eyebrow">BookShop Dashboard</span>
                <h1>Manage your book inventory with less friction.</h1>
                <p class="lead">Browse your catalog, add fresh titles, update pricing, and delete old records from one clean workflow built with Servlet, JSP, and MySQL.</p>
                <div class="actions">
                    <a class="btn btn-primary" href="<%= request.getContextPath() %>/books">Open Inventory</a>
                    <a class="btn btn-secondary" href="<%= request.getContextPath() %>/book-form.jsp">Add a Book</a>
                </div>
            </article>

            <aside class="panel feature-panel">
                <div class="feature-card">
                    <strong>Fast CRUD Flow</strong>
                    <span>Create, edit, and remove records with focused screens and direct actions.</span>
                </div>
                <div class="feature-card">
                    <strong>Cleaner Browsing</strong>
                    <span>Use the improved list page to scan inventory faster and manage rows more comfortably.</span>
                </div>
                <div class="feature-card">
                    <strong>Tomcat Friendly</strong>
                    <span>Everything stays within plain JSP, Servlet, JDBC, and your existing MySQL-backed setup.</span>
                </div>
            </aside>
        </section>
    </main>
</body>
</html>
