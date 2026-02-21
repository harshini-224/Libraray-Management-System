package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import beans.Book;
import beans.BookIssued;
import beans.Register;
import factory.DBConn;

public class LibraryDAOImpl implements LibraryDAO {

	static LibraryDAO dao;
	Connection con;
	Statement stmt;
	PreparedStatement pstmt1, pstmt2, pstmt3, pstmt4;
	ResultSet rs;

	private LibraryDAOImpl() {
		try {
			con = DBConn.getConn();
			stmt = con.createStatement();
			pstmt1 = con.prepareStatement("insert into register values (?,?,?,?,?,?,?)");
			pstmt2 = con.prepareStatement("insert into book values (?,?,?,?,?,?,?)");
			pstmt3 = con.prepareStatement(
					"update book set bookName=?, author=?, price=?, publisher=?, publishingYear=?, qtyAvailable=? where isbn=?");
			pstmt4 = con.prepareStatement(
					"insert into bookissued (issueid, isbn, bookName, regId, name, reservedate, status) values (?,?,?,?,?,?,?)");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static LibraryDAO getInstance() {
		if (dao == null)
			dao = new LibraryDAOImpl();
		return dao;
	}

	@Override
	public boolean register(Register reg) {
		boolean flag = false;
		try {
			int regId = 0;
			rs = stmt.executeQuery("select max(regid) from register");
			if (rs.next()) {
				regId = rs.getInt(1);
			}
			regId++;

			pstmt1.setInt(1, regId);
			pstmt1.setString(2, reg.getName());
			pstmt1.setString(3, reg.getEmail());
			pstmt1.setString(4, reg.getPass());
			pstmt1.setLong(5, reg.getMobile());
			pstmt1.setString(6, reg.getAddress());
			pstmt1.setString(7, reg.getRoleName());
			int i = pstmt1.executeUpdate();
			if (i == 1) {
				flag = true;
				System.out.println("register added, regId:" + regId);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public boolean login(String email, String pass, String roleName) {
		boolean flag = false;
		try {
			rs = stmt.executeQuery("select * from register where email='" + email + "' and pass='" + pass
					+ "' and roleName='" + roleName + "'");
			if (rs.next()) {
				flag = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public int findRegIdByEmail(String email) {
		int regId = 0;
		try {
			rs = stmt.executeQuery("select regId from register where email='" + email + "'");
			if (rs.next()) {
				regId = rs.getInt(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return regId;
	}

	@Override
	public boolean addBook(Book book) {
		boolean flag = false;
		try {
			pstmt2.setString(1, book.getIsbn());
			pstmt2.setString(2, book.getBookName());
			pstmt2.setString(3, book.getAuthor());
			pstmt2.setDouble(4, book.getPrice());
			pstmt2.setString(5, book.getPublisherl());
			pstmt2.setInt(6, book.getPublishingYear());
			pstmt2.setInt(7, book.getQtyAvailable());
			int i = pstmt2.executeUpdate();
			System.out.println("Book added");
			flag = true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e);
		}
		return flag;
	}

	@Override
	public boolean updateBook(Book book) {
		boolean flag = false;
		try {
			pstmt3.setString(1, book.getBookName());
			pstmt3.setString(2, book.getAuthor());
			pstmt3.setDouble(3, book.getPrice());
			pstmt3.setString(4, book.getPublisherl());
			pstmt3.setInt(5, book.getPublishingYear());
			pstmt3.setInt(6, book.getQtyAvailable());
			pstmt3.setString(7, book.getIsbn());
			int i = pstmt3.executeUpdate();
			if (i == 1) flag = true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return flag;
	}

	@Override
	public boolean deleteBook(String isbn) {
		boolean flag = false;
		try {
			int i = stmt.executeUpdate("delete from book where isbn='" + isbn + "'");
			if (i == 1) {
				System.out.println(isbn + " book deleted");
				flag = true;
			}
			else
				System.out.println(isbn + " book deletion failed");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public List<Book> findAllBooks() {
		List<Book> books = new ArrayList<Book>();
		try {
			rs = stmt.executeQuery("select * from book");
			while (rs.next()) {
				Book book = new Book(rs.getString(1), rs.getString(2), rs.getString(3), rs.getDouble(4),
						rs.getString(5), rs.getInt(6), rs.getInt(7));
				books.add(book);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return books;
	}

	@Override
	public Book searchBookByName(String bookName) {
		Book book = null;
		try {
			rs = stmt.executeQuery("select * from book where bookName like '%" + bookName + "%'");
			if (rs.next()) {
				book = new Book(rs.getString(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getString(5),
						rs.getInt(6), rs.getInt(7));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return book;
	}

	public String findBookNameByIsbn(String isbn) {
		String bookName = "";
		try {
			rs = stmt.executeQuery("select bookName from book where isbn='" + isbn + "'");
			if (rs.next()) {
				bookName = rs.getString(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookName;
	}

	public String findNameByRegId(int regId) {
		String name = "";
		try {
			rs = stmt.executeQuery("select name from register where regId=" + regId);
			if (rs.next()) {
				name = rs.getString(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return name;
	}

	@Override
	public boolean reserveBook(String isbn, int regId) {
		boolean flag = false;
		int qtyAvailable = 0;
		int issueId = 0;
		String name = "";
		int i = 0, j = 0;
		String bookName = "";
		name = findNameByRegId(regId);
		bookName = findBookNameByIsbn(isbn);
		try {
			con.setAutoCommit(false);
			rs = stmt.executeQuery("select qtyAvailable from book where isbn='" + isbn + "'");
			if (rs.next()) {
				qtyAvailable = rs.getInt(1);
				if (qtyAvailable > 0) {
					qtyAvailable--;
					i = stmt.executeUpdate(
							"update book set qtyAvailable=" + qtyAvailable + " where isbn='" + isbn + "'");
					rs = stmt.executeQuery("select max(issueId) from bookIssued");
					if (rs.next()) {
						issueId = rs.getInt(1);
					} // 3rd if()
					issueId++;

					pstmt4.setInt(1, issueId);
					pstmt4.setString(2, isbn);
					pstmt4.setString(3, bookName);
					pstmt4.setInt(4, regId);
					pstmt4.setString(5, name);
					pstmt4.setDate(6, new java.sql.Date(System.currentTimeMillis()));
					pstmt4.setString(7, "RESERVED");
					j = pstmt4.executeUpdate();
				} // 2nd if()
			} // 1st if()
			if (i == 1 && j == 1) {
				con.commit();
				flag = true;
				System.out.println("Book " + bookName + " issued to " + name);
			} else {
				con.rollback();
				flag = false;
				System.out.println("Book " + bookName + " issued failed to " + name);
			}
		} catch (Exception e) {
			flag = false;
		}
		return flag;
	}

	@Override
	public List<BookIssued> findReservedBooks() {
		List<BookIssued> books = new ArrayList<BookIssued>();
		try {
			rs = stmt.executeQuery("select * from bookissued where reserveDate IS NOT NULL AND status='RESERVED'");
			while (rs.next()) {
				BookIssued bIssued = new BookIssued(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4),
						rs.getString(5), rs.getDate(6), null, null, null);
				books.add(bIssued);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return books;
	}

	@Override
	public boolean issueBook(int issueId) {
		boolean flag = false;
		try {
			int i = stmt.executeUpdate(
					"update bookissued set issuedate=CURDATE(), status='ISSUED' WHERE issueId=" + issueId);
			if (i == 1) {
				flag = true;
				System.out.println(issueId + " book issued");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public List<BookIssued> findIssuedBooks() {
		List<BookIssued> books = new ArrayList<BookIssued>();
		try {
			rs = stmt.executeQuery("select * from bookissued where issueDate IS NOT NULL AND status='ISSUED'");
			while (rs.next()) {
				BookIssued bIssued = new BookIssued(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4),
						rs.getString(5), rs.getDate(6), null, null, null);
				books.add(bIssued);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return books;
	}

	@Override
	public boolean returnBook(int issueId) {
		boolean flag = false;
		try {
			int i = stmt.executeUpdate(
					"update bookissued set returnedDate=CURDATE(), status='RETURNED' WHERE issueId=" + issueId);
			if (i == 1) {
				flag = true;
				System.out.println(issueId + " book returned");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public boolean renewalBook(int issueId) {
		boolean flag = false;
		try {
			int i = stmt.executeUpdate(
					"update bookissued set renewalDate=CURDATE(), status='RENEWALED' WHERE issueId=" + issueId);
			if (i == 1) {
				flag = true;
				System.out.println(issueId + " book renewaled");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
}
