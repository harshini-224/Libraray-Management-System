package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import beans.Book;
import dao.LibraryDAO;
import dao.LibraryDAOImpl;

@WebServlet("/BookServlet")
public class BookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		LibraryDAO dao = LibraryDAOImpl.getInstance();
		
		if ("list".equals(action)) {
			List<Book> books = dao.findAllBooks();
			String json = new Gson().toJson(books);
			response.setContentType("application/json");
			response.getWriter().write(json);
		} else if ("search".equals(action)) {
			String name = request.getParameter("name");
			Book book = dao.searchBookByName(name);
			String json = new Gson().toJson(book);
			response.setContentType("application/json");
			response.getWriter().write(json);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		LibraryDAO dao = LibraryDAOImpl.getInstance();

		if ("add".equals(action)) {
			String isbn = request.getParameter("isbn");
			String name = request.getParameter("name");
			String author = request.getParameter("author");
			double price = Double.parseDouble(request.getParameter("price"));
			String publisher = request.getParameter("publisher");
			int year = Integer.parseInt(request.getParameter("year"));
			int qty = Integer.parseInt(request.getParameter("qty"));

			Book book = new Book(isbn, name, author, price, publisher, year, qty);
			boolean success = dao.addBook(book);
			response.getWriter().write(success ? "success" : "failed");
		} else if ("update".equals(action)) {
			String isbn = request.getParameter("isbn");
			String name = request.getParameter("name");
			String author = request.getParameter("author");
			double price = Double.parseDouble(request.getParameter("price"));
			String publisher = request.getParameter("publisher");
			int year = Integer.parseInt(request.getParameter("year"));
			int qty = Integer.parseInt(request.getParameter("qty"));

			Book book = new Book(isbn, name, author, price, publisher, year, qty);
			boolean success = dao.updateBook(book);
			response.getWriter().write(success ? "success" : "failed");
		} else if ("delete".equals(action)) {
			String isbn = request.getParameter("isbn");
			boolean success = dao.deleteBook(isbn);
			response.getWriter().write(success ? "success" : "failed");
		}
	}
}
