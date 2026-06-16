package com.lab7.listener;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Đọc số khách từ file visitors.txt
        ServletContext application = sce.getServletContext();
        Integer visitors = 0;
        try {
            String path = application.getRealPath("/visitors.txt");
            List<String> lines = Files.readAllLines(Paths.get(path));
            visitors = Integer.parseInt(lines.get(0));
        } catch (Exception e) {
            visitors = 100000; // khởi tạo nếu file chưa có
        }
        application.setAttribute("visitors", visitors);
        System.out.println("Visitors initialized: " + visitors);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Ghi số khách hiện tại vào file
        ServletContext application = sce.getServletContext();
        Integer visitors = (Integer) application.getAttribute("visitors");
        try {
            String path = application.getRealPath("/visitors.txt");
            byte[] data = String.valueOf(visitors).getBytes();
            Files.write(Paths.get(path), data, StandardOpenOption.CREATE);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Visitors saved: " + visitors);
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        // Mỗi session mới tăng số khách
        ServletContext application = se.getSession().getServletContext();
        Integer visitors = (Integer) application.getAttribute("visitors");
        if (visitors == null) visitors = 0;
        visitors++;
        application.setAttribute("visitors", visitors);
        System.out.println("New session created, visitors: " + visitors);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        // Không làm gì khi session kết thúc (không giảm số khách)
    }
}