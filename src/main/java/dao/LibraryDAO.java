package dao;

import java.util.List;

import beans.Book;
import beans.BookIssued;
import beans.Register;

public interface LibraryDAO {
  public boolean register(Register reg);

  public boolean login(String email, String pass, String roleName);

  public int findRegIdByEmail(String email);

  public boolean addBook(Book book);

  public boolean updateBook(Book book);

  public boolean deleteBook(String isbn);

  public List<Book> findAllBooks();

  public Book searchBookByName(String bookName);

  public boolean reserveBook(String isbn, int regId);

  public List<BookIssued> findReservedBooks();

  public boolean issueBook(int issueId);

  public List<BookIssued> findIssuedBooks();

  public boolean returnBook(int issueId);

  public boolean renewalBook(int issueId);
}
