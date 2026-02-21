package servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import beans.BookIssued;
import dao.LibraryDAO;
import dao.LibraryDAOImpl;

@WebServlet("/IssueServlet")
public class IssueServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		LibraryDAO dao = LibraryDAOImpl.getInstance();
		
		if ("listReserved".equals(action)) {
			List<BookIssued> books = dao.findReservedBooks();
			response.setContentType("application/json");
			response.getWriter().write(new Gson().toJson(books));
		} else if ("listIssued".equals(action)) {
			List<BookIssued> books = dao.findIssuedBooks();
			response.setContentType("application/json");
			response.getWriter().write(new Gson().toJson(books));
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		LibraryDAO dao = LibraryDAOImpl.getInstance();

		if ("reserve".equals(action)) {
			String isbn = request.getParameter("isbn");
			int regId = Integer.parseInt(request.getParameter("regId"));
			boolean success = dao.reserveBook(isbn, regId);
			response.getWriter().write(success ? "success" : "failed");
		} else if ("issue".equals(action)) {
			int issueId = Integer.parseInt(request.getParameter("issueId"));
			boolean success = dao.issueBook(issueId);
			response.getWriter().write(success ? "success" : "failed");
		} else if ("return".equals(action)) {
			int issueId = Integer.parseInt(request.getParameter("issueId"));
			boolean success = dao.returnBook(issueId);
			response.getWriter().write(success ? "success" : "failed");
		} else if ("renewal".equals(action)) {
			int issueId = Integer.parseInt(request.getParameter("issueId"));
			boolean success = dao.renewalBook(issueId);
			response.getWriter().write(success ? "success" : "failed");
		}
	}
}
