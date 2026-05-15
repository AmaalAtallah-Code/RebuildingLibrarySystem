package dao;

import model.Book;
import util.JPAUtil;
import javax.persistence.EntityManager;
import java.util.List;

public class BookDAO {
    public void addBook(Book book) {
        EntityManager em = JPAUtil.getFactory().createEntityManager();
        em.getTransaction().begin();
        em.persist(book);
        em.getTransaction().commit();
        em.close();
    }

    public List<Book> getAllBooks() {
        EntityManager em = JPAUtil.getFactory().createEntityManager();
        List<Book> books = em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
        em.close();
        return books;
    }
}
