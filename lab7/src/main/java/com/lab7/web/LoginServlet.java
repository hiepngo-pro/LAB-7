package com.lab7.web;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lab7.dao.UserDAO;
import com.lab7.entity.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Nếu đã đăng nhập thì chuyển về home
        if (req.getSession().getAttribute("user") != null) {
            resp.sendRedirect(req.getContextPath() + "/home");
        } else {
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            User user = userDAO.findById(username);
            if (user == null) {
                req.setAttribute("message", "Sai tên đăng nhập!");
            } else if (!user.getPassword().equals(password)) {
                req.setAttribute("message", "Sai mật khẩu!");
            } else {
                req.getSession().setAttribute("user", user);
                req.setAttribute("message", "Đăng nhập thành công!");
                resp.sendRedirect(req.getContextPath() + "/home");
                return;
            }
        } catch (Exception e) {
            req.setAttribute("message", "Lỗi hệ thống: " + e.getMessage());
        }
        // Nếu có lỗi, quay lại login
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    public void destroy() {
        userDAO.close();
    }
}