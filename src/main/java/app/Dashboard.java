package app;

import dao.BookDAO;
import dao.BookDAOImpl;
import model.Book;

import java.util.Scanner;

public class Dashboard {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        BookDAO dao =
                new BookDAOImpl();

        while(true) {

            System.out.println(
                    """
                    ==============================
                    BOOK MANAGEMENT SYSTEM
                    ==============================
                    1 Add Book
                    2 View Book
                    3 View All
                    4 Update
                    5 Delete
                    6 Exit

                    Enter Choice:
                    """
            );

            int choice =
                    sc.nextInt();

            switch(choice) {

                case 1 -> {

                    System.out.print("ID: ");
                    int id =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print("Title: ");
                    String title =
                            sc.nextLine();

                    System.out.print("Author: ");
                    String author =
                            sc.nextLine();

                    System.out.print("Price: ");
                    double price =
                            sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Category: ");
                    String category =
                            sc.nextLine();

                    dao.addBook(
                            new Book(
                                    id,
                                    title,
                                    author,
                                    price,
                                    category
                            )
                    );
                }

                case 2 -> {

                    System.out.print("Book ID: ");

                    System.out.println(
                            dao.getBookById(
                                    sc.nextInt()
                            )
                    );
                }

                case 3 ->

                        dao.getAllBooks()
                                .forEach(
                                        System.out::println
                                );

                case 4 -> {

                    System.out.print("ID: ");

                    int id =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print("New Title: ");
                    String title =
                            sc.nextLine();

                    System.out.print("New Author: ");
                    String author =
                            sc.nextLine();

                    System.out.print("New Price: ");
                    double price =
                            sc.nextDouble();

                    sc.nextLine();

                    System.out.print("New Category: ");
                    String category =
                            sc.nextLine();

                    dao.updateBook(
                            new Book(
                                    id,
                                    title,
                                    author,
                                    price,
                                    category
                            )
                    );
                }

                case 5 -> {

                    System.out.print("Book ID: ");

                    dao.deleteBook(
                            sc.nextInt()
                    );
                }

                case 6 -> {

                    System.out.println(
                            "Application Closed"
                    );

                    System.exit(0);
                }

                default ->

                        System.out.println(
                                "Invalid Choice"
                        );
            }
        }
    }
}