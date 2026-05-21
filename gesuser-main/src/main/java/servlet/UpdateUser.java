package servlet;

import bean.User;
import exception.DuplicateEmailException;
import exception.InvalidInputException;
import exception.UserNotFoundException;
import service.UserService;
import util.Flash;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/update")
public class UpdateUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final UserService userService = new UserService();

    /**
     * BEFORE: silent redirect to list when user not found — user had no idea why.
     *         Duplicate import of java.io.IOException.
     *
     * AFTER : UserNotFoundException → flash error on list page.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        try {
            int id = Integer.parseInt(idParam);
            request.setAttribute("user", userService.getUserById(id));
            request.getRequestDispatcher("/WEB-INF/updateUser.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            Flash.error(request, "Invalid request: the user ID is malformed.");
            response.sendRedirect("list");
        } catch (UserNotFoundException e) {
            Flash.error(request, e.getMessage());
            response.sendRedirect("list");
        }
    }

    /**
     * BEFORE: silent redirect on every failure path; user lost their input.
     *         Duplicate import of java.io.IOException.
     *
     * AFTER : validation / duplicate-email errors forward back to the form
     *         with the submitted values pre-filled and the error displayed.
     *         Only truly unrecoverable cases (user vanished) redirect.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam  = request.getParameter("id");
        String name     = request.getParameter("name");
        String email    = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            int id = Integer.parseInt(idParam);
            userService.updateUser(id, name, email, password);
            Flash.success(request, "User \"" + name.trim() + "\" was updated successfully.");
            response.sendRedirect("list");

        } catch (NumberFormatException e) {
            Flash.error(request, "Invalid request: the user ID is malformed.");
            response.sendRedirect("list");

        } catch (UserNotFoundException e) {
            Flash.error(request, e.getMessage());
            response.sendRedirect("list");

        } catch (InvalidInputException | DuplicateEmailException e) {
            // Re-display form with submitted values so the user doesn't retype everything
            User formUser = new User();
            try { formUser.setId(Integer.parseInt(idParam)); } catch (NumberFormatException ignored) {}
            formUser.setName(name);
            formUser.setEmail(email);
            formUser.setPassword(password);

            request.setAttribute("user",  formUser);
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/updateUser.jsp").forward(request, response);
        }
    }
}
