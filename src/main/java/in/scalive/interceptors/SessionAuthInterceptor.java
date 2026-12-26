package in.scalive.interceptors;

import java.io.PrintWriter;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class SessionAuthInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		
		HttpSession session = request.getSession(false);
		System.out.println("Path"+" "+request.getRequestURI());
		System.out.println("Method"+" "+request.getMethod());
		System.out.println("session present ?:"+" "+(session != null));
		if(session != null) {
			System.out.println("session id"+" "+session.getId());
			System.out.println("userId"+" "+session.getAttribute("userId"));
		}
		if(session == null || session.getAttribute("userId") == null) {
			response.setStatus(401); // unauthorized
			response.setContentType("application/json");
			PrintWriter pw = response.getWriter();
			pw.write("{\"error\" : \"Please Login first\"}"); 
			return false;
		}
		Long userId = (Long)session.getAttribute("userId");
		String userRole = (String)session.getAttribute("userRole");
		
		request.setAttribute("currentUserId", userId);
		request.setAttribute("currentUserRole", userRole);
		
		String path = request.getRequestURI();
		String method = request.getMethod();
		if(path.startsWith("/api/categories")) {
			if(!method.equals("GET") && !"ADMIN".equals(userRole)) {
				response.setStatus(403); // forbidden
				response.setContentType("application/json");
				PrintWriter pw = response.getWriter();
				pw.write("{\"error\" : \"Admin access required\"}"); 
				return false;
			}
		}
		 return true;
	}

	
}
