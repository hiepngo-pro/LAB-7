package com.lab7.web;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lab7.dao.FavoriteManager;
import com.lab7.entity.Video;

@WebServlet("/nonFavoriteVideos")
public class NonFavoriteVideosServlet extends HttpServlet {
    private FavoriteManager manager;

    @Override
    public void init() {
        manager = new FavoriteManager();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Video> videos = manager.findVideosByFavoriteStatus(false);
        req.setAttribute("videos", videos);
        req.getRequestDispatcher("/WEB-INF/views/non-favorite-videos.jsp").forward(req, resp);
    }

    @Override
    public void destroy() {
        manager.close();
    }
}