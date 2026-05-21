package servlet;

import service.UserService;
import util.Flash;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/list")
public class ListUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final UserService userService = new UserService();

    /**
     * BEFORE: only fetched the user list.
     * AFTER : also transfers any flash messages (success/error) stored in the
     *         session by the other servlets into request scope so the JSP can
     *         display them once and discard them.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Flash.transfer(request); // session flash → request attributes

        request.setAttribute("users", userService.getAllUsers());
        request.getRequestDispatcher("/WEB-INF/listUser.jsp").forward(request, response);
    }
}
