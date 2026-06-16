package com.lab7.filter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lab7.entity.User;

@WebFilter(filterName = "AuthFilter", urlPatterns = {"/admin/*", "/home"})
public class AuthFilter implements Filter {

    // Các URL không cần đăng nhập (cho phép truy cập tự do)
    private static final List<String> PUBLIC_URLS = Arrays.asList("/login", "/index.jsp", "/visitors.txt");

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Không cần làm gì
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        String contextPath = req.getContextPath();

        // Loại bỏ contextPath để so sánh
        String path = uri.substring(contextPath.length());

        // Cho phép các URL công khai
        if (PUBLIC_URLS.contains(path) || path.startsWith("/login") || path.startsWith("/logout")) {
            chain.doFilter(request, response);
            return;
        }

        // Kiểm tra đăng nhập
        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null) {
            // Chưa đăng nhập -> chuyển đến trang login
            resp.sendRedirect(contextPath + "/login");
            return;
        }

        // Nếu URL bắt đầu bằng /admin/ thì yêu cầu quyền admin
        if (path.startsWith("/admin/")) {
            if (!user.isAdmin()) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Bạn không có quyền truy cập trang này.");
                return;
            }
        }

        // Cho phép đi tiếp
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Không cần làm gì
    }
}