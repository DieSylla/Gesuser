package util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

/**
 * One-shot session flash messages — survive a redirect, are consumed on
 * the next read so they never show twice.
 *
 * Usage in servlet (after operation):
 *   Flash.success(request, "User created.");
 *   response.sendRedirect("list");
 *
 * Usage in destination servlet (before forwarding to JSP):
 *   Flash.transfer(request);   // moves flash → request scope
 *
 * Usage in JSP (JSTL):
 *   <c:if test="${not empty success}">...</c:if>
 *   <c:if test="${not empty error}">...</c:if>
 */
public final class Flash {

    public static final String SUCCESS = "flash_success";
    public static final String ERROR   = "flash_error";

    private Flash() {}

    /** Store a success flash in the session. */
    public static void success(HttpServletRequest request, String message) {
        request.getSession().setAttribute(SUCCESS, message);
    }

    /** Store an error flash in the session. */
    public static void error(HttpServletRequest request, String message) {
        request.getSession().setAttribute(ERROR, message);
    }

    /**
     * Moves flash attributes from the session into request scope, then
     * removes them from the session.  Call this in any servlet that
     * displays a page after a redirect (e.g. ListUser).
     */
    public static void transfer(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return;

        String success = (String) session.getAttribute(SUCCESS);
        String error   = (String) session.getAttribute(ERROR);

        if (success != null) {
            request.setAttribute("success", success);
            session.removeAttribute(SUCCESS);
        }
        if (error != null) {
            request.setAttribute("error", error);
            session.removeAttribute(ERROR);
        }
    }
}
