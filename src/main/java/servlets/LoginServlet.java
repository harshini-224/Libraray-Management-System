package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.LibraryDAO;
import dao.LibraryDAOImpl;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String email = request.getParameter("email").trim();
		String pass = request.getParameter("pass").trim();
		String role = request.getParameter("role").trim();

		LibraryDAO dao = LibraryDAOImpl.getInstance();
		boolean isValid = dao.login(email, pass, role);

		if (isValid) {
			HttpSession session = request.getSession();
			int regId = dao.findRegIdByEmail(email);
			session.setAttribute("userEmail", email);
			session.setAttribute("userRole", role);
			session.setAttribute("regId", regId);
			
			if (role.equalsIgnoreCase("Librarian")) {
				response.sendRedirect("AdminDashboard.html");
			} else if (role.equalsIgnoreCase("Student") || role.equalsIgnoreCase("Faculty")) {
				response.sendRedirect("StudentDashboard.html");
			} else {
				response.sendRedirect("Login.html?error=invalid_role");
			}
		} else {
			out.println("<script>alert('Invalid Credentials'); window.location='Login.html';</script>");
		}
	}
}
