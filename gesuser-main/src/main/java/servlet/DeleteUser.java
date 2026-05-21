package servlet;

import exception.UserNotFoundException;
import service.UserService;
import util.Flash;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/delete")
public class DeleteUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final UserService userService = new UserService();

    /**
     * BEFORE: NumberFormatException silently swallowed → user got no feedback.
     *         Deletion of a non-existent ID was also silent.
     *         Duplicate import of java.io.IOException.
     *
     * AFTER : every failure path sets a flash error that appears on the list page.
     *         UserNotFoundException means the ID was valid but the user is gone.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        try {
            int id = Integer.parseInt(idParam);
            userService.deleteUser(id);
            Flash.success(request, "User was deleted successfully.");

        } catch (NumberFormatException e) {
            Flash.error(request, "Invalid request: the user ID is malformed.");
        } catch (UserNotFoundException e) {
            Flash.error(request, e.getMessage());
        }

        response.sendRedirect("list");
    }
}
