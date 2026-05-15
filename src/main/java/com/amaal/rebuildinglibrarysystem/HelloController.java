package com.amaal.rebuildinglibrarysystem;

import dao.BookDAO;
import model.Book;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import java.util.List;

public class HelloController {

    @FXML private TextField txtTitle;
    @FXML private TextField txtAuthor;
    @FXML private TableView<Book> bookTable;

    private BookDAO bookDAO = new BookDAO();

    @FXML
    protected void onAddButtonClick() {
        String title = txtTitle.getText();
        String author = txtAuthor.getText();

        if (title != null && !title.isEmpty() && author != null && !author.isEmpty()) {
            Book book = new Book(title, author);
            bookDAO.addBook(book); // حفظ في قاعدة البيانات عبر JPA
            loadBooks(); // تحديث الجدول
            txtTitle.clear();
            txtAuthor.clear();
        }
    }

    public void loadBooks() {
        List<Book> books = bookDAO.getAllBooks();
        if (books != null) {
            bookTable.setItems(FXCollections.observableArrayList(books));
        }
    }

    @FXML
    public void initialize() {
        loadBooks(); // تحميل البيانات عند فتح البرنامج
    }
}