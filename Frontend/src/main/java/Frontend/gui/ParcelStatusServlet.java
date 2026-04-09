package Frontend.gui;

import Frontend.business.JWTUtil;
import Frontend.business.ParcelServiceClient;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ParcelStatusServlet")
public class ParcelStatusServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get JWT token from cookie
        String token = null;
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("jwt_token")) {
                    token = cookie.getValue();
                }
            }
        }

        // Validate token
        if (token == null || !JWTUtil.isValid(token)) {
            response.sendRedirect("index.html");
            return;
        }

        // Get userId from token
        String userId = JWTUtil.getUserId(token);

        // Call ParcelBackend REST API
        String xml = ParcelServiceClient.getParcelsXML(userId);

        // Pass XML to JSP
        request.setAttribute("parcelsXML", xml);
        request.setAttribute("userId", userId);
        request.getRequestDispatcher("parcelStatus.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}