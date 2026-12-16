package com.bridgelabz.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/** Handles POST submitted from login.html. */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String user = request.getParameter("user");
        String password = request.getParameter("pwd");
        if (!LoginValidator.validName(user)) {
            request.setAttribute("error",
                    "Name must start with a capital letter and contain at least 3 letters.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        if (!LoginValidator.validPassword(password)) {
            request.setAttribute("error",
                    "Password must have at least 8 characters, one uppercase letter, one digit and exactly one special character.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        if (LoginValidator.authenticate(user, password)) {
            request.setAttribute("user", user);
            request.getRequestDispatcher("/LoginSuccess.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Invalid username or password.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
