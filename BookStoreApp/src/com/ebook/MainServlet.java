package com.ebook;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MainServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String SELECT_ALL_BOOKS = "SELECT id, title, author, price FROM books ORDER BY id DESC";
    private static final String SELECT_BOOK_BY_ID = "SELECT id, title, author, price FROM books WHERE id = ?";
    private static final String INSERT_BOOK = "INSERT INTO books(title, author, price) VALUES (?, ?, ?)";
    private static final String UPDATE_BOOK = "UPDATE books SET title = ?, author = ?, price = ? WHERE id = ?";
    private static final String DELETE_BOOK = "DELETE FROM books WHERE id = ?";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String servletPath = request.getServletPath();

        try {
            if ("/edit".equals(servletPath)) {
                showEditForm(request, response);
                return;
            }
            listBooks(request, response);
        } catch (IllegalArgumentException exception) {
            response.sendRedirect(request.getContextPath() + "/books");
        } catch (SQLException exception) {
            throw new ServletException("Unable to process the request.", exception);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String servletPath = request.getServletPath();
        try {
            if ("/add".equals(servletPath)) {
                insertBook(request, response);
                return;
            }
            if ("/update".equals(servletPath)) {
                updateBook(request, response);
                return;
            }
            if ("/delete".equals(servletPath)) {
                deleteBook(request, response);
                return;
            }
            response.sendRedirect(request.getContextPath() + "/books");
        } catch (IllegalArgumentException exception) {
            handleValidationFailure(request, response, servletPath, exception.getMessage());
        } catch (SQLException exception) {
            throw new ServletException("Unable to save the book.", exception);
        }
    }

    private void listBooks(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        List<Book> books = new ArrayList<Book>();

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_BOOKS);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String title = resultSet.getString("title");
                String author = resultSet.getString("author");
                double price = resultSet.getDouble("price");
                books.add(new Book(id, title, author, price));
            }
        }

        request.setAttribute("books", books);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/books.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = parseId(request.getParameter("id"));

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BOOK_BY_ID)) {

            preparedStatement.setInt(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (!resultSet.next()) {
                    response.sendRedirect(request.getContextPath() + "/books");
                    return;
                }

                Book existingBook = new Book(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getDouble("price"));

                request.setAttribute("book", existingBook);
                RequestDispatcher dispatcher = request.getRequestDispatcher("/book-form.jsp");
                dispatcher.forward(request, response);
            }
        }
    }

    private void insertBook(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        Book book = readBookFromRequest(request, false);

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT_BOOK)) {

            preparedStatement.setString(1, book.getTitle());
            preparedStatement.setString(2, book.getAuthor());
            preparedStatement.setDouble(3, book.getPrice());
            preparedStatement.executeUpdate();
        }

        response.sendRedirect(request.getContextPath() + "/books");
    }

    private void updateBook(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        Book book = readBookFromRequest(request, true);

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_BOOK)) {

            preparedStatement.setString(1, book.getTitle());
            preparedStatement.setString(2, book.getAuthor());
            preparedStatement.setDouble(3, book.getPrice());
            preparedStatement.setInt(4, book.getId());
            preparedStatement.executeUpdate();
        }

        response.sendRedirect(request.getContextPath() + "/books");
    }

    private void deleteBook(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = parseId(request.getParameter("id"));

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(DELETE_BOOK)) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }

        response.sendRedirect(request.getContextPath() + "/books");
    }

    private Book readBookFromRequest(HttpServletRequest request, boolean includeId) {
        String title = sanitize(request.getParameter("title"));
        String author = sanitize(request.getParameter("author"));
        double price = parsePrice(request.getParameter("price"));

        if (includeId) {
            int id = parseId(request.getParameter("id"));
            return new Book(id, title, author, price);
        }

        return new Book(title, author, price);
    }

    private void handleValidationFailure(HttpServletRequest request, HttpServletResponse response,
            String servletPath, String errorMessage) throws ServletException, IOException {
        Book draftBook = new Book();
        draftBook.setTitle(request.getParameter("title"));
        draftBook.setAuthor(request.getParameter("author"));

        String priceValue = request.getParameter("price");
        if (priceValue != null && !priceValue.trim().isEmpty()) {
            try {
                draftBook.setPrice(Double.parseDouble(priceValue));
            } catch (NumberFormatException exception) {
                draftBook.setPrice(0);
            }
        }

        if ("/update".equals(servletPath)) {
            String idValue = request.getParameter("id");
            if (idValue != null && !idValue.trim().isEmpty()) {
                try {
                    draftBook.setId(Integer.parseInt(idValue));
                } catch (NumberFormatException exception) {
                    draftBook.setId(0);
                }
            }
        }

        request.setAttribute("errorMessage", errorMessage);
        request.setAttribute("book", draftBook);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/book-form.jsp");
        dispatcher.forward(request, response);
    }

    private String sanitize(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Missing required field.");
        }

        String trimmedValue = value.trim();
        if (trimmedValue.isEmpty()) {
            throw new IllegalArgumentException("Field cannot be empty.");
        }

        return trimmedValue;
    }

    private int parseId(String idValue) {
        try {
            return Integer.parseInt(idValue);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Invalid book id.", exception);
        }
    }

    private double parsePrice(String priceValue) {
        try {
            double price = Double.parseDouble(priceValue);
            if (price < 0) {
                throw new IllegalArgumentException("Price cannot be negative.");
            }
            return price;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Invalid book price.", exception);
        }
    }
}
