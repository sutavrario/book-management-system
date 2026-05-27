package dao;

import exception.BookException;
import model.Book;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAOImpl implements BookDAO {

    @Override
    public void addBook(Book book) {

        String sql =
                """
                INSERT INTO BOOKS
                VALUES(?,?,?,?,?)
                """;

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1,
                    book.getBookId());

            ps.setString(2,
                    book.getTitle());

            ps.setString(3,
                    book.getAuthor());

            ps.setDouble(4,
                    book.getPrice());

            ps.setString(5,
                    book.getCategory());

            ps.executeUpdate();

            System.out.println(
                    "Book Added"
            );
        }

        catch (SQLException ex) {

            throw new BookException(
                    ex.getMessage()
            );
        }
    }

    @Override
    public Book getBookById(int id) {

        String sql =
                "SELECT * FROM BOOKS WHERE BOOK_ID=?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1,id);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                return new Book(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getDouble(4),
                        rs.getString(5)
                );
            }

            throw new BookException(
                    "Book Not Found"
            );
        }

        catch(SQLException ex) {

            throw new BookException(
                    ex.getMessage()
            );
        }
    }

    @Override
    public List<Book> getAllBooks() {

        List<Book> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM BOOKS";

        try (
                Connection con =
                        DBConnection.getConnection();

                Statement st =
                        con.createStatement()
        ) {

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                list.add(
                        new Book(
                                rs.getInt(1),
                                rs.getString(2),
                                rs.getString(3),
                                rs.getDouble(4),
                                rs.getString(5)
                        )
                );
            }

            return list;
        }

        catch(SQLException ex) {

            throw new BookException(
                    ex.getMessage()
            );
        }
    }

    @Override
    public void updateBook(Book book) {

        String sql =
                """
                UPDATE BOOKS
                SET TITLE=?,
                AUTHOR=?,
                PRICE=?,
                CATEGORY=?
                WHERE BOOK_ID=?
                """;

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1,
                    book.getTitle());

            ps.setString(2,
                    book.getAuthor());

            ps.setDouble(3,
                    book.getPrice());

            ps.setString(4,
                    book.getCategory());

            ps.setInt(5,
                    book.getBookId());

            ps.executeUpdate();

            System.out.println(
                    "Book Updated"
            );
        }

        catch(SQLException ex) {

            throw new BookException(
                    ex.getMessage()
            );
        }
    }

    @Override
    public void deleteBook(int id) {

        String sql =
                "DELETE FROM BOOKS WHERE BOOK_ID=?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1,id);

            ps.executeUpdate();

            System.out.println(
                    "Book Deleted"
            );
        }

        catch(SQLException ex) {

            throw new BookException(
                    ex.getMessage()
            );
        }
    }
}