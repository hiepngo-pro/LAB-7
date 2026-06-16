package com.lab7.filter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.lab7.entity.User;

@WebFilter(filterName = "LoggerFilter", urlPatterns = "/admin/*")
public class LoggerFilter implements Filter {
    private String logFilePath;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logFilePath = filterConfig.getServletContext().getRealPath("/logs/admin-access.log");
        // Tạo file nếu chưa có
        try {
            Files.createDirectories(Paths.get(logFilePath).getParent());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;
        String username = (user != null) ? user.getId() : "anonymous";

        String uri = req.getRequestURI();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        String logEntry = String.format("[%s] User: %s, URI: %s%n", timestamp, username, uri);

        // Ghi log vào file
        try {
            Files.write(Paths.get(logFilePath), logEntry.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Tiếp tục xử lý
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Không cần làm gì
    }
}