
package umt.stepin.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import umt.stepin.dao.UserDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect(
            request.getContextPath() + "/login.jsp"
        );
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        System.out.println("================================");
        System.out.println("       STEPIN LOGIN DEBUG       ");
        System.out.println("================================");
        System.out.println("Email received: " + email);

        try {

            // Check empty input
            if (email == null || password == null
                    || email.trim().isEmpty()
                    || password.isEmpty()) {

                request.setAttribute(
                    "error",
                    "Please enter your email and password."
                );

                request.getRequestDispatcher("/login.jsp")
                        .forward(request, response);
                return;
            }

            // Authenticate user
            UserDAO dao = new UserDAO();

            int[] user = dao.login(email.trim(), password);

            System.out.println(
                "Login result: " + (user != null)
            );

            // Invalid login
            if (user == null) {

                System.out.println("LOGIN FAILED");

                request.setAttribute(
                    "error",
                    "Invalid email or password."
                );

                request.getRequestDispatcher("/login.jsp")
                        .forward(request, response);

                return;
            }

            // Get user information
            int userId = user[0];
            int roleNumber = user[1];

            System.out.println("User ID: " + userId);
            System.out.println("Role number: " + roleNumber);

            // Determine role
            String role;

            switch (roleNumber) {

                case 1:
                    role = "Student";
                    break;

                case 2:
                    role = "Employer";
                    break;

                case 3:
                    role = "Administrator";
                    break;

                default:
                    throw new ServletException(
                        "Invalid user role number: " + roleNumber
                    );
            }

            System.out.println("Role: " + role);

            // Create new session
            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);

            session.setAttribute("userId", userId);
            session.setAttribute("role", role);

            session.setMaxInactiveInterval(30 * 60);

            // Redirect according to role
            String contextPath = request.getContextPath();

            if ("Student".equals(role)) {

                System.out.println("Redirecting to Student Dashboard");

                response.sendRedirect(
                    contextPath + "/student/dashboard.jsp"
                );

            } else if ("Employer".equals(role)) {

                System.out.println("Redirecting to Employer Dashboard");

                response.sendRedirect(
                    contextPath + "/employer/dashboard.jsp"
                );

            } else if ("Administrator".equals(role)) {

                System.out.println("Redirecting to Admin Dashboard");

                response.sendRedirect(
                    contextPath + "/admin/dashboard"
                );
            }

            System.out.println("LOGIN SUCCESS");
            System.out.println("================================");

        } catch (Exception e) {

            System.out.println("LOGIN ERROR OCCURRED");
            e.printStackTrace();

            throw new ServletException(
                "Login failed.",
                e
            );
        }
    }
}
