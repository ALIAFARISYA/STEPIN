
package umt.stepin.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import umt.stepin.dao.UserDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        // Basic validation
        if (name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            password == null || password.length() < 8 ||
            role == null || role.trim().isEmpty()) {

            showError(request, response,
                "Please complete all required fields. Password must contain at least 8 characters.");
            return;
        }

        name = name.trim();
        email = email.trim();

        try {

            UserDAO dao = new UserDAO();

            boolean success;

            // =========================
            // STUDENT REGISTRATION
            // =========================

            if ("Student".equals(role)) {

                String matricNo =
                    request.getParameter("matricNo");

                String programme =
                    request.getParameter("programme");

                String university =
                    request.getParameter("university");

                if (isEmpty(matricNo) ||
                    isEmpty(programme) ||
                    isEmpty(university)) {

                    showError(request, response,
                        "Please complete all student information.");
                    return;
                }

                success = dao.registerStudent(
                    name,
                    email,
                    password,
                    matricNo.trim(),
                    programme.trim(),
                    university.trim()
                );
            }

            // =========================
            // EMPLOYER REGISTRATION
            // =========================

            else if ("Employer".equals(role)) {

                String companyName =
                    request.getParameter("companyName");

                String website =
                    request.getParameter("website");

                String address =
                    request.getParameter("address");

                if (isEmpty(companyName)) {

                    showError(request, response,
                        "Company name is required.");
                    return;
                }

                success = dao.registerEmployer(
                    name,
                    email,
                    password,
                    companyName.trim(),
                    website == null ? "" : website.trim(),
                    address == null ? "" : address.trim()
                );
            }

            else {

                showError(request, response,
                    "Invalid registration role.");
                return;
            }

            // =========================
            // REGISTRATION RESULT
            // =========================

            if (success) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/login.jsp?registered=true"
                );

            } else {

                showError(request, response,
                    "Registration was unsuccessful. Please try again.");
            }

        } catch (SQLException e) {

            e.printStackTrace();

            // Duplicate email or another unique constraint
            if ("23000".equals(e.getSQLState())) {

                showError(request, response,
                    "This email, matric number or other unique information is already registered.");

            } else {

                showError(request, response,
                    "Database error occurred. Please check your information and try again.");
            }

        } catch (Exception e) {

            e.printStackTrace();

            showError(request, response,
                "An unexpected error occurred during registration.");
        }
    }


    // Check empty values
    private boolean isEmpty(String value) {

        return value == null || value.trim().isEmpty();
    }


    // Display error on registration page
    private void showError(
            HttpServletRequest request,
            HttpServletResponse response,
            String message)
            throws ServletException, IOException {

        request.setAttribute("error", message);

        request.getRequestDispatcher("/register.jsp")
            .forward(request, response);
    }
}
