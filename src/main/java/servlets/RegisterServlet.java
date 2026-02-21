package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import beans.Register;
import dao.LibraryDAO;
import dao.LibraryDAOImpl;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		try {
			String name = request.getParameter("name").trim();
			String email = request.getParameter("email").trim();
			String pass = request.getParameter("pass").trim();
			long mobile = Long.parseLong(request.getParameter("mobile").trim());
			String address = request.getParameter("address").trim();
			String roleName = request.getParameter("roleName").trim();

			Register reg = new Register(0, name, email, pass, mobile, address, roleName);
			
			LibraryDAO dao = LibraryDAOImpl.getInstance();
			boolean success = dao.register(reg);

			if (success) {
				out.println("<script>alert('Registration Successful!'); window.location='Login.html';</script>");
			} else {
				out.println("<script>alert('Registration Failed. Please try again.'); window.location='Register.html';</script>");
			}
		} catch (Exception e) {
			e.printStackTrace();
			out.println("<script>alert('Error: " + e.getMessage() + "'); window.location='Register.html';</script>");
		}
	}
}