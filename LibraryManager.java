

import java.util.*;

public class LibraryManager<T extends Book> {
    private List<T> books = Collections.synchronizedList(new ArrayList<>());

    public void addBook(T book) {
        books.add(book);
        System.out.println("Book added: " + book);
    }

    public T findBookById(int id) throws Exception {
        for (T b : books)
            if (b.getId() == id)
                return b;
        throw new Exception("Book with ID " + id + " not found!");
    }

    public void lendBook(int id) {
        try {
            T book = findBookById(id);
            if (book.isAvailable()) {
                book.lendBook();
                System.out.println("Book lent successfully!");
            } else {
                System.out.println("Book already lent!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void autoSaveThread() {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(1000);
                System.out.println("Auto-saving book data in background...");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        t.start();
    }

    public List<T> getAllBooks() {
        return books;
    }
}