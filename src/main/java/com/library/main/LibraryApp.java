package com.library.main;

import com.library.dao.BookDAO;
import com.library.dao.TaskDAO;
import com.library.model.Book;
import com.library.model.Task;

import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {

        BookDAO bookDAO = new BookDAO();
        TaskDAO taskDAO = new TaskDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("""
                1. Add Book
                2. View Books
                3. View Single Book
                4. Delete Book
                5. Add Task
                6. View Tasks
                7. Exit
                """);

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 : {
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Genre: ");
                    String genre = sc.nextLine();
                    bookDAO.addBook(new Book(title, author, genre));
                    break;
                }

                case 2 : bookDAO.viewBooks();
                         break;

                case 3 : {
                    System.out.print("Book ID: ");
                    bookDAO.viewBook(sc.nextInt());
                    break;
                }
                case 4 : {
                    System.out.print("Book ID: ");
                    bookDAO.deleteBook(sc.nextInt());
                    break;
                }
                case 5 : {
                    System.out.print("Task Title: ");
                    String t = sc.nextLine();
                    System.out.print("Description: ");
                    String d = sc.nextLine();
                    System.out.print("Category: ");
                    String c = sc.nextLine();
                    System.out.print("Status (READ/PENDING): ");
                    String s = sc.nextLine();
                    System.out.print("Book ID: ");
                    int bid = sc.nextInt();

                    taskDAO.addTask(new Task(t, d, c, s, bid));
                    break;
                }

                case 6 : taskDAO.viewTasks();
                         break;

                case 7 : {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
            }
        }
    }
}

