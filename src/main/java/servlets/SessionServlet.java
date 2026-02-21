package servlets;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;

@WebServlet("/SessionServlet")
public class SessionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		Map<String, Object> sessionData = new HashMap<>();
		
		if (session != null) {
			sessionData.put("email", session.getAttribute("userEmail"));
			sessionData.put("role", session.getAttribute("userRole"));
			sessionData.put("regId", session.getAttribute("regId"));
			sessionData.put("isLoggedIn", true);
		} else {
			sessionData.put("isLoggedIn", false);
		}
		
		response.setContentType("application/json");
		response.getWriter().write(new Gson().toJson(sessionData));
	}
}
