package com.app.web;

import com.app.dao.UserDAO;
import com.app.util.SecurityUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, java.io.IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, java.io.IOException {

        String name = req.getParameter("name") == null ? "" : req.getParameter("name").trim();
        String email = req.getParameter("email") == null ? "" : req.getParameter("email").trim();
        String password = req.getParameter("password");

        if (name.isEmpty() || email.isEmpty() || password == null || password.length() < 6) {
            req.setAttribute("error", "Fill all fields (password min 6).");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
            return;
        }

        if (userDAO.emailExists(email)) {
            req.setAttribute("error", "Email already exists.");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
            return;
        }

        String hash = SecurityUtil.hash(password);
        int userId = userDAO.createUser(name, email, hash);

        HttpSession session = req.getSession(true);
        session.setAttribute("userId", userId);
        session.setAttribute("userName", name);

        resp.sendRedirect(req.getContextPath() + "/notes");
    }
}