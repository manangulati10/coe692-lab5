package Frontend.gui;

import Frontend.business.JWTUtil;
import Frontend.persistence.User_CRUD;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userId = request.getParameter("userid");
        String password = request.getParameter("password");

        if (userId == null || password == null || 
            userId.trim().isEmpty() || password.trim().isEmpty()) {
            response.sendRedirect("loginFailed.jsp");
            return;
        }

        // Authenticate against frontend_db
        String[] userInfo = User_CRUD.authenticate(userId.trim(), password);

        if (userInfo == null) {
            response.sendRedirect("loginFailed.jsp");
            return;
        }

        String role = userInfo[1];

        // Create JWT token
        String token = JWTUtil.createToken(userId.trim(), role);

        // Store token in cookie
        Cookie jwtCookie = new Cookie("jwt_token", token);
        jwtCookie.setMaxAge(3600); 
        jwtCookie.setPath("/");
        response.addCookie(jwtCookie);

        // Redirect based on role
        if (role.equalsIgnoreCase("TENANT")) {
            response.sendRedirect("ParcelStatusServlet");
        } else {
            response.sendRedirect("loginFailed.jsp");
        }
    }
}