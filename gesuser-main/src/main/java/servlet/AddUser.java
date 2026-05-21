package servlet;

import exception.DuplicateEmailException;
import exception.InvalidInputException;
import service.UserService;
import util.Flash;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/add")
public class AddUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final UserService userService = new UserService();

    /** Show the empty form. */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/addUser.jsp").forward(request, response);
    }

    /**
     * BEFORE: called UserDao.add() directly, no validation, no feedback.
     * AFTER : delegates to UserService (validation + duplicate check),
     *         flashes success or re-displays form with inline error.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name     = request.getParameter("name");
        String email    = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            userService.addUser(name, email, password);
            Flash.success(request, "User \"" + name.trim() + "\" was added successfully.");
            response.sendRedirect("list");

        } catch (InvalidInputException | DuplicateEmailException e) {
            // Re-display form with the error and the values already typed
            request.setAttribute("error",    e.getMessage());
            request.setAttribute("formName",  name);
            request.setAttribute("formEmail", email);
            request.getRequestDispatcher("/WEB-INF/addUser.jsp").forward(request, response);
        }
    }
}
