package servlet;

import exception.InvalidCredentialsException;
import exception.InvalidInputException;
import service.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class Login extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final AuthService authService = new AuthService();

    /** Show the login form. Redirect to list if already authenticated. */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getSession(false) != null
                && request.getSession(false).getAttribute(AuthService.SESSION_USER) != null) {
            response.sendRedirect("list");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    /**
     * Process credentials — re-display form on failure, redirect to list on
     * success.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            authService.login(email, password, request);
            response.sendRedirect("list");

        } catch (InvalidInputException | InvalidCredentialsException e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("formEmail", email);
            request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
        }
    }
}
