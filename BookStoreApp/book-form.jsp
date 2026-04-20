<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.ebook.Book" %>
<%
    Book book = (Book) request.getAttribute("book");
    boolean editMode = book != null;
    String errorMessage = (String) request.getAttribute("errorMessage");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= editMode ? "Edit Book" : "Add Book" %> - BookShop</title>
    <style>
        :root {
            --bg: #edf3ff;
            --panel: rgba(255, 255, 255, 0.96);
            --ink: #12244d;
            --muted: #617295;
            --primary: #1f3c88;
            --primary-2: #2f61d1;
            --line: rgba(31, 60, 136, 0.12);
            --danger-bg: #fff1f2;
            --danger-border: #fecdd3;
            --danger-text: #9f1239;
        }

        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            min-height: 100vh;
            display: grid;
            place-items: center;
            padding: 24px;
            font-family: "Segoe UI", Tahoma, sans-serif;
            color: var(--ink);
            background:
                radial-gradient(circle at top right, rgba(146, 180, 255, 0.28), transparent 22%),
                radial-gradient(circle at bottom left, rgba(64, 190, 255, 0.12), transparent 20%),
                linear-gradient(180deg, #f9fbff 0%, var(--bg) 100%);
        }

        .shell {
            width: min(100%, 940px);
            display: grid;
            grid-template-columns: 0.9fr 1.1fr;
            gap: 22px;
        }

        .panel {
            background: var(--panel);
            border: 1px solid var(--line);
            border-radius: 28px;
            box-shadow: 0 18px 55px rgba(31, 60, 136, 0.11);
        }

        .info {
            padding: 30px;
            background: linear-gradient(160deg, rgba(255,255,255,0.98), rgba(226,237,255,0.94));
        }

        .info h1 {
            margin: 10px 0 14px;
            font-size: clamp(2rem, 4vw, 3rem);
            line-height: 1;
            color: var(--primary);
        }

        .info p {
            margin: 0;
            color: var(--muted);
            line-height: 1.7;
        }

        .info-badge {
            display: inline-block;
            padding: 8px 12px;
            border-radius: 999px;
            background: #e5eeff;
            color: var(--primary);
            font-size: 0.85rem;
            font-weight: 800;
            text-transform: uppercase;
            letter-spacing: 0.05em;
        }

        .tips {
            margin-top: 22px;
            display: grid;
            gap: 12px;
        }

        .tip {
            padding: 14px 16px;
            border-radius: 18px;
            background: rgba(255,255,255,0.84);
            border: 1px solid rgba(31, 60, 136, 0.08);
        }

        .tip strong {
            display: block;
            margin-bottom: 5px;
            color: var(--primary);
        }

        .tip span {
            color: var(--muted);
            font-size: 0.95rem;
            line-height: 1.55;
        }

        .form-panel {
            padding: 30px;
        }

        .form-panel h2 {
            margin: 0 0 8px;
            color: var(--primary);
            font-size: 1.8rem;
        }

        .form-panel p {
            margin: 0 0 22px;
            color: var(--muted);
        }

        .error {
            margin-bottom: 16px;
            padding: 12px 14px;
            border-radius: 14px;
            color: var(--danger-text);
            background: var(--danger-bg);
            border: 1px solid var(--danger-border);
            font-weight: 600;
        }

        .field {
            margin-bottom: 18px;
        }

        label {
            display: block;
            margin-bottom: 8px;
            font-weight: 700;
            color: var(--primary);
        }

        input {
            width: 100%;
            padding: 14px 16px;
            border: 1px solid rgba(31, 60, 136, 0.16);
            border-radius: 14px;
            font-size: 1rem;
            transition: border-color 0.2s ease, box-shadow 0.2s ease, transform 0.2s ease;
            background: #ffffff;
        }

        input:focus {
            outline: none;
            border-color: var(--primary);
            box-shadow: 0 0 0 4px rgba(31, 60, 136, 0.12);
            transform: translateY(-1px);
        }

        .actions {
            display: flex;
            gap: 12px;
            flex-wrap: wrap;
            margin-top: 24px;
        }

        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            border: 0;
            border-radius: 14px;
            padding: 13px 18px;
            font-size: 1rem;
            font-weight: 700;
            text-decoration: none;
            cursor: pointer;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }

        .btn:hover {
            transform: translateY(-2px);
        }

        .btn-primary {
            color: #ffffff;
            background: linear-gradient(135deg, var(--primary) 0%, var(--primary-2) 100%);
            box-shadow: 0 12px 30px rgba(31, 60, 136, 0.24);
        }

        .btn-secondary {
            color: var(--primary);
            background: #eef4ff;
            border: 1px solid rgba(31, 60, 136, 0.1);
        }

        @media (max-width: 860px) {
            .shell {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
    <main class="shell">
        <section class="panel info">
            <span class="info-badge"><%= editMode ? "Edit Mode" : "Create Mode" %></span>
            <h1><%= editMode ? "Refine a book record" : "Add a fresh title" %></h1>
            <p><%= editMode ? "Update details carefully so your catalog stays clean, readable, and accurate." : "Capture a new book with clear details so it appears immediately in your inventory list." %></p>

            <div class="tips">
                <div class="tip">
                    <strong>Readable Titles</strong>
                    <span>Use clean title text so searching and browsing stay easy on the inventory page.</span>
                </div>
                <div class="tip">
                    <strong>Consistent Pricing</strong>
                    <span>Enter numeric prices clearly to keep your listing professional and easy to compare.</span>
                </div>
                <div class="tip">
                    <strong>Quick Workflow</strong>
                    <span>Save changes here and jump straight back to the books table to continue managing records.</span>
                </div>
            </div>
        </section>

        <section class="panel form-panel">
            <h2><%= editMode ? "Update Book" : "Book Details" %></h2>
            <p><%= editMode ? "Adjust the selected book and save your edits." : "Fill in the fields below to create a new book entry." %></p>

            <% if (errorMessage != null && !errorMessage.trim().isEmpty()) { %>
            <div class="error"><%= errorMessage %></div>
            <% } %>

            <form action="<%= request.getContextPath() %>/<%= editMode && book.getId() > 0 ? "update" : "add" %>" method="post">
                <% if (editMode) { %>
                <input type="hidden" name="id" value="<%= book.getId() %>">
                <% } %>

                <div class="field">
                    <label for="title">Title</label>
                    <input id="title" name="title" type="text" required placeholder="Enter the book title" value="<%= editMode ? book.getTitle() : "" %>">
                </div>

                <div class="field">
                    <label for="author">Author</label>
                    <input id="author" name="author" type="text" required placeholder="Enter the author name" value="<%= editMode ? book.getAuthor() : "" %>">
                </div>

                <div class="field">
                    <label for="price">Price</label>
                    <input id="price" name="price" type="number" min="0" step="0.01" required placeholder="Enter price" value="<%= editMode ? book.getPrice() : "" %>">
                </div>

                <div class="actions">
                    <button class="btn btn-primary" type="submit"><%= editMode ? "Save Changes" : "Save Book" %></button>
                    <a class="btn btn-secondary" href="<%= request.getContextPath() %>/books">Back to Books</a>
                </div>
            </form>
        </section>
    </main>
</body>
</html>
