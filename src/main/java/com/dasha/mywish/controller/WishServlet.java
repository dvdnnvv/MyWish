package com.dasha.mywish.controller;

import com.dasha.mywish.dao.WishDao;
import com.dasha.mywish.model.User;
import com.dasha.mywish.model.Wish;
import com.dasha.mywish.service.WishService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;

@WebServlet("/wishes/*")
public class WishServlet extends HttpServlet {

    private WishService wishService;

    @Override
    public void init() throws ServletException {
        Connection connection = (Connection) getServletContext().getAttribute("DBConnection");
        WishDao wishDao = new WishDao(connection);
        this.wishService = new WishService(wishDao);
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
            createWish(request, response, user);
        } else if (path.startsWith("/delete/")) {
            deleteWish(request, response, user);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void createWish(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String priceStr = request.getParameter("price");
        String url = request.getParameter("url");
        String priority = request.getParameter("priority");
        String commentForGiver = request.getParameter("commentForGiver");
        String wishlistIdStr = request.getParameter("wishlistId");

        if (name == null || name.trim().isEmpty() || wishlistIdStr == null) {
            request.setAttribute("error", "Название желания и вишлист обязательны");
            response.sendRedirect(request.getContextPath() + "/wishlists");
            return;
        }

        Long wishlistId;
        try {
            wishlistId = Long.parseLong(wishlistIdStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Неверный идентификатор вишлиста");
            response.sendRedirect(request.getContextPath() + "/wishlists");
            return;
        }

        Double price = null;
        if (priceStr != null && !priceStr.trim().isEmpty()) {
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
            }
        }

        Wish wish = new Wish();
        wish.setName(name.trim());
        wish.setDescription(description != null ? description.trim() : null);
        wish.setPrice(price);
        wish.setUrl(url);
        wish.setPriority(priority != null ? priority : "medium");
        wish.setCommentForGiver(commentForGiver);
        wish.setWishlistId(wishlistId);

        boolean success = wishService.createWish(wish);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/wishlists");
        } else {
            request.setAttribute("error", "Не удалось создать желание");
            response.sendRedirect(request.getContextPath() + "/wishlists");
        }
    }

    private void deleteWish(HttpServletRequest request, HttpServletResponse response, User user) throws IOException {
        String path = request.getPathInfo();
        String wishIdStr = path.substring("/delete/".length());

        Long wishId;
        try {
            wishId = Long.parseLong(wishIdStr);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неверный идентификатор желания");
            return;
        }

        boolean success = wishService.deleteWish(wishId);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/wishlists");
        } else {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Не удалось удалить желание");
        }
    }
}