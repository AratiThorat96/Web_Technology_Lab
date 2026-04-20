<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ebook.Book" %>
<%
    List<Book> books = (List<Book>) request.getAttribute("books");
    int totalBooks = books == null ? 0 : books.size();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>BookShop Inventory</title>
    <style>
        :root {
            --bg: #edf3ff;
            --panel: rgba(255, 255, 255, 0.96);
            --ink: #12244d;
            --muted: #617295;
            --primary: #1f3c88;
            --primary-2: #2f61d1;
            --success: #1f7a5b;
            --danger: #c0392b;
            --line: rgba(31, 60, 136, 0.12);
            --soft: #eff4ff;
        }

        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: "Segoe UI", Tahoma, sans-serif;
            color: var(--ink);
            background:
                radial-gradient(circle at top left, rgba(146, 180, 255, 0.34), transparent 26%),
                radial-gradient(circle at bottom right, rgba(76, 201, 240, 0.16), transparent 22%),
                linear-gradient(180deg, #f8fbff 0%, var(--bg) 100%);
        }

        .page {
            width: min(1180px, calc(100% - 32px));
            margin: 0 auto;
            padding: 36px 0 54px;
        }

        .hero {
            display: grid;
            grid-template-columns: 1fr auto;
            gap: 18px;
            align-items: center;
            padding: 28px;
            border-radius: 28px;
            background: linear-gradient(135deg, rgba(255,255,255,0.96), rgba(230,239,255,0.96));
            border: 1px solid var(--line);
            box-shadow: 0 18px 55px rgba(31, 60, 136, 0.10);
        }

        .hero h1 {
            margin: 0;
            font-size: clamp(2rem, 4vw, 3.1rem);
            color: var(--primary);
        }

        .subtitle {
            margin: 10px 0 0;
            max-width: 640px;
            color: var(--muted);
            line-height: 1.6;
        }

        .hero-actions {
            display: flex;
            gap: 12px;
            flex-wrap: wrap;
            justify-content: flex-end;
        }

        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            border: none;
            border-radius: 14px;
            padding: 12px 18px;
            text-decoration: none;
            font-weight: 700;
            cursor: pointer;
            transition: transform 0.2s ease, box-shadow 0.2s ease, opacity 0.2s ease;
        }

        .btn:hover {
            transform: translateY(-2px);
            opacity: 0.96;
        }

        .btn-primary {
            background: linear-gradient(135deg, var(--primary) 0%, var(--primary-2) 100%);
            color: #ffffff;
            box-shadow: 0 12px 30px rgba(31, 60, 136, 0.24);
        }

        .btn-ghost {
            background: #ffffff;
            color: var(--primary);
            border: 1px solid var(--line);
        }

        .stats {
            display: grid;
            grid-template-columns: repeat(3, minmax(0, 1fr));
            gap: 16px;
            margin-top: 20px;
        }

        .stat-card {
            padding: 18px 20px;
            border-radius: 20px;
            background: var(--panel);
            border: 1px solid var(--line);
            box-shadow: 0 10px 30px rgba(31, 60, 136, 0.07);
        }

        .stat-label {
            display: block;
            color: var(--muted);
            font-size: 0.9rem;
            margin-bottom: 6px;
        }

        .stat-value {
            font-size: 1.8rem;
            font-weight: 800;
            color: var(--primary);
        }

        .toolbar {
            display: grid;
            grid-template-columns: 1fr auto;
            gap: 16px;
            align-items: center;
            margin-top: 24px;
            padding: 20px;
            border-radius: 22px;
            background: var(--panel);
            border: 1px solid var(--line);
            box-shadow: 0 12px 30px rgba(31, 60, 136, 0.07);
        }

        .search {
            width: 100%;
            padding: 13px 16px;
            border: 1px solid rgba(31, 60, 136, 0.16);
            border-radius: 14px;
            font-size: 1rem;
            background: #ffffff;
        }

        .search:focus {
            outline: none;
            border-color: var(--primary);
            box-shadow: 0 0 0 4px rgba(31, 60, 136, 0.12);
        }

        .filter-note {
            color: var(--muted);
            font-size: 0.94rem;
            font-weight: 600;
        }

        .table-shell {
            margin-top: 20px;
            overflow: hidden;
            border-radius: 24px;
            background: var(--panel);
            border: 1px solid var(--line);
            box-shadow: 0 18px 42px rgba(31, 60, 136, 0.10);
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 16px 18px;
            text-align: left;
            border-bottom: 1px solid rgba(31, 60, 136, 0.08);
        }

        th {
            color: #ffffff;
            background: linear-gradient(135deg, var(--primary) 0%, #284ea8 100%);
            font-size: 0.95rem;
            letter-spacing: 0.02em;
        }

        tbody tr {
            transition: background 0.2s ease, transform 0.2s ease;
        }

        tbody tr:nth-child(even) {
            background: #f8fbff;
        }

        tbody tr:hover {
            background: #eef4ff;
        }

        .price-chip {
            display: inline-flex;
            align-items: center;
            padding: 8px 12px;
            border-radius: 999px;
            background: #edf4ff;
            color: var(--primary);
            font-weight: 700;
        }

        .actions {
            display: flex;
            gap: 8px;
            flex-wrap: wrap;
        }

        .btn-edit {
            background: var(--success);
            color: #ffffff;
        }

        .btn-delete {
            background: var(--danger);
            color: #ffffff;
        }

        .inline-form {
            margin: 0;
        }

        .empty-state {
            padding: 34px 20px;
            text-align: center;
            color: var(--muted);
        }

        .hidden-row {
            display: none;
        }

        @media (max-width: 900px) {
            .hero,
            .toolbar {
                grid-template-columns: 1fr;
            }

            .hero-actions {
                justify-content: flex-start;
            }

            .stats {
                grid-template-columns: 1fr;
            }
        }

        @media (max-width: 780px) {
            table, thead, tbody, th, td, tr {
                display: block;
            }

            thead {
                display: none;
            }

            tbody tr {
                margin: 12px;
                border: 1px solid rgba(31, 60, 136, 0.08);
                border-radius: 18px;
                overflow: hidden;
                background: #ffffff;
            }

            tbody td {
                border-bottom: 1px solid rgba(31, 60, 136, 0.08);
            }

            tbody td::before {
                content: attr(data-label);
                display: block;
                margin-bottom: 6px;
                font-weight: 700;
                color: var(--primary);
            }
        }
    </style>
</head>
<body>
    <main class="page">
        <section class="hero">
            <div>
                <h1>Book Inventory</h1>
                <p class="subtitle">Track your catalog with a cleaner dashboard, faster browsing, and direct CRUD actions in one place.</p>
            </div>
            <div class="hero-actions">
                <a class="btn btn-ghost" href="<%= request.getContextPath() %>/index.jsp">Home</a>
                <a class="btn btn-primary" href="<%= request.getContextPath() %>/book-form.jsp">Add New Book</a>
            </div>
        </section>

        <section class="stats">
            <article class="stat-card">
                <span class="stat-label">Total Books</span>
                <span class="stat-value" id="totalBooks"><%= totalBooks %></span>
            </article>
            <article class="stat-card">
                <span class="stat-label">Visible Rows</span>
                <span class="stat-value" id="visibleBooks"><%= totalBooks %></span>
            </article>
            <article class="stat-card">
                <span class="stat-label">Inventory Status</span>
                <span class="stat-value"><%= totalBooks > 0 ? "Active" : "Empty" %></span>
            </article>
        </section>

        <section class="toolbar">
            <input id="searchBooks" class="search" type="text" placeholder="Search by title, author, or price">
            <div class="filter-note" id="filterNote">Showing all books</div>
        </section>

        <section class="table-shell">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Title</th>
                        <th>Author</th>
                        <th>Price</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody id="booksTableBody">
                    <%
                        if (books == null || books.isEmpty()) {
                    %>
                    <tr>
                        <td class="empty-state" colspan="5">No books are available in the database yet.</td>
                    </tr>
                    <%
                        } else {
                            for (Book book : books) {
                    %>
                    <tr class="book-row" data-search="<%= (book.getTitle() + " " + book.getAuthor() + " " + String.format("%.2f", book.getPrice())).toLowerCase() %>">
                        <td data-label="ID"><%= book.getId() %></td>
                        <td data-label="Title"><%= book.getTitle() %></td>
                        <td data-label="Author"><%= book.getAuthor() %></td>
                        <td data-label="Price"><span class="price-chip">&#8377;<%= String.format("%.2f", book.getPrice()) %></span></td>
                        <td data-label="Actions">
                            <div class="actions">
                                <a class="btn btn-edit" href="<%= request.getContextPath() %>/edit?id=<%= book.getId() %>">Edit</a>
                                <form class="inline-form" action="<%= request.getContextPath() %>/delete" method="post" onsubmit="return confirm('Delete this book permanently?');">
                                    <input type="hidden" name="id" value="<%= book.getId() %>">
                                    <button class="btn btn-delete" type="submit">Delete</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                    <%
                            }
                        }
                    %>
                </tbody>
            </table>
        </section>
    </main>

    <script>
        (function () {
            const searchInput = document.getElementById("searchBooks");
            const rows = Array.from(document.querySelectorAll(".book-row"));
            const visibleBooks = document.getElementById("visibleBooks");
            const filterNote = document.getElementById("filterNote");

            if (!searchInput || rows.length === 0) {
                return;
            }

            function updateFilter() {
                const query = searchInput.value.trim().toLowerCase();
                let visibleCount = 0;

                rows.forEach(function (row) {
                    const haystack = row.getAttribute("data-search") || "";
                    const match = haystack.indexOf(query) !== -1;
                    row.classList.toggle("hidden-row", !match);
                    if (match) {
                        visibleCount += 1;
                    }
                });

                visibleBooks.textContent = String(visibleCount);
                filterNote.textContent = query ? "Filtered by: " + query : "Showing all books";
            }

            searchInput.addEventListener("input", updateFilter);
        }());
    </script>
</body>
</html>
