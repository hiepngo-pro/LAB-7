package com.lab7.web;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lab7.dao.FavoriteManager;
import com.lab7.entity.Video;

@WebServlet("/searchByDateRange")
public class SearchByDateRangeServlet extends HttpServlet {
    private FavoriteManager manager;

    @Override
    public void init() {
        manager = new FavoriteManager();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date minDate = sdf.parse(req.getParameter("minDate"));
            Date maxDate = sdf.parse(req.getParameter("maxDate"));
            List<Video> videos = manager.findVideosByDateRange(minDate, maxDate);
            req.setAttribute("videos", videos);
            req.setAttribute("minDate", req.getParameter("minDate"));
            req.setAttribute("maxDate", req.getParameter("maxDate"));
        } catch (ParseException e) {
            req.setAttribute("error", "Lỗi định dạng ngày: " + e.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/views/search-by-date-range.jsp").forward(req, resp);
    }

    @Override
    public void destroy() {
        manager.close();
    }
}