package shtms.controller.base;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import shtms.util.ViewConstants;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Base servlet that provides common error handling and logging.
 */
public abstract class BaseHttpServlet extends HttpServlet {
    protected final Logger LOGGER = Logger.getLogger(getClass().getName());

    /**
     * Handles exceptions by logging and forwarding to an error page.
     *
     * @param request  HttpServletRequest
     * @param response HttpServletResponse
     * @param e        Exception that occurred
     * @throws ServletException if forwarding fails
     * @throws IOException      if forwarding fails
     */
    protected void handleException(HttpServletRequest request, HttpServletResponse response, Exception e)
            throws ServletException, IOException {
        LOGGER.log(Level.SEVERE, "Error processing request: " + request.getRequestURI(), e);
        request.setAttribute("errorMessage", e.getMessage());
        request.getRequestDispatcher(ViewConstants.ERROR_PAGE).forward(request, response);
    }

    /**
     * Parses an integer parameter safely. If parsing fails, returns null and logs a warning.
     *
     * @param request    HttpServletRequest
     * @param paramName  Name of the parameter
     * @param allowEmpty If true, empty string returns null; otherwise, treat as error
     * @return Integer value or null if invalid
     */
    protected Integer parseIntParam(HttpServletRequest request, String paramName, boolean allowEmpty) {
        String value = request.getParameter(paramName);
        if (value == null || value.trim().isEmpty()) {
            if (!allowEmpty) {
                LOGGER.warning("Missing required integer parameter: " + paramName);
            }
            return null;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            LOGGER.log(Level.WARNING, "Invalid integer parameter: " + paramName + " = " + value, e);
            return null;
        }
    }
}