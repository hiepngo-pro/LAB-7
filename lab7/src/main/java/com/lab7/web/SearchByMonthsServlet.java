package com.lab7.web;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lab7.dao.FavoriteManager;
import com.lab7.entity.Video;

@WebServlet("/searchByMonths")
public class SearchByMonthsServlet extends HttpServlet {
    private FavoriteManager manager;

    @Override
    public void init() {
        manager = new FavoriteManager();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String[] monthValues = req.getParameterValues("months");
        List<Integer> months = new ArrayList<>();
        if (monthValues != null) {
            for (String m : monthValues) {
                months.add(Integer.valueOf(m));
            }
        }
        List<Video> videos = manager.findVideosByMonths(months);
        req.setAttribute("videos", videos);
        req.setAttribute("selectedMonths", months);
        req.getRequestDispatcher("/WEB-INF/views/search-by-months.jsp").forward(req, resp);
    }

    @Override
    public void destroy() {
        manager.close();
    }
}