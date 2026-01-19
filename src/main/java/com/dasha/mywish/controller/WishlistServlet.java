package com.dasha.mywish.controller;

import com.dasha.mywish.dao.WishlistDao;
import com.dasha.mywish.model.User;
import com.dasha.mywish.model.Wishlist;
import com.dasha.mywish.service.WishlistService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet("/wishlists/*")
public class WishlistServlet extends HttpServlet {

    private WishlistService wishlistService;

    @Override
    public void init() throws ServletException {
        Connection connection = (Connection) getServletContext().getAttribute("DBConnection");
        WishlistDao wishlistDao = new WishlistDao(connection);
        this.wishlistService = new WishlistService(wishlistDao);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/auth");
            return;
        }

        User user = (User) session.getAttribute("user");
        String path = request.getPathInfo();

        if (path == null || path.equals("/")) {

            showUserWishlists(request, response, user);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/auth");
            return;
        }

        User user = (User) session.getAttribute("user");
        String path = request.getPathInfo();

        if (path == null || path.equals("/")) {
            createWishlist(request, response, user);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showUserWishlists(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        List<Wishlist> wishlists = wishlistService.getUserWishlists(user.getId());


        request.setAttribute("wishlists", wishlists);
        request.getRequestDispatcher("/WEB-INF/views/my-wishlists.jsp").forward(request, response);
    }

    private void createWishlist(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        boolean isPublic = "on".equals(request.getParameter("isPublic"));

        if (title == null || title.trim().isEmpty()) {
            request.setAttribute("error", "Название вишлиста обязательно");
            showUserWishlists(request, response, user);
            return;
        }

        Wishlist wishlist = new Wishlist();
        wishlist.setTitle(title.trim());
        wishlist.setDescription(description != null ? description.trim() : null);
        wishlist.setIsPublic(isPublic);
        wishlist.setUserId(user.getId());

        boolean success = wishlistService.createWishlist(wishlist);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/wishlists");
        } else {
            request.setAttribute("error", "Не удалось создать вишлист");
            showUserWishlists(request, response, user);
        }
    }
}