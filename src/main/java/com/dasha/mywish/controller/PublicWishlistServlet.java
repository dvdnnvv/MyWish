package com.dasha.mywish.controller;

import com.dasha.mywish.dao.UserDao;
import com.dasha.mywish.dao.WishlistDao;
import com.dasha.mywish.dao.WishDao;
import com.dasha.mywish.dao.ReservationDao;
import com.dasha.mywish.model.Wishlist;
import com.dasha.mywish.model.Wish;
import com.dasha.mywish.service.WishlistService;
import com.dasha.mywish.service.WishService;
import com.dasha.mywish.service.ReservationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/public/wishlist/*")
public class PublicWishlistServlet extends HttpServlet {

    private WishlistService wishlistService;
    private WishService wishService;
    private ReservationService reservationService;

    @Override
    public void init() throws ServletException {
        Connection connection = (Connection) getServletContext().getAttribute("DBConnection");

        ReservationDao reservationDao = new ReservationDao(connection);
        WishDao wishDao = new WishDao(connection);
        WishlistDao wishlistDao = new WishlistDao(connection);
        UserDao userDao = new UserDao(connection);

        this.wishlistService = new WishlistService(wishlistDao);
        this.wishService = new WishService(wishDao);
        this.reservationService = new ReservationService(reservationDao, wishDao, wishlistDao, userDao);

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Вишлист не указан");
            return;
        }

        String wishlistIdStr = pathInfo.substring(1);

        Long wishlistId;
        try {
            wishlistId = Long.parseLong(wishlistIdStr);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неверный ID вишлиста");
            return;
        }

        Wishlist wishlist = wishlistService.getWishlistById(wishlistId);

        if (wishlist == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Вишлист не найден");
            return;
        }
        if (!wishlist.getIsPublic()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Этот вишлист приватный");
            return;
        }

        List<Wish> wishes = wishService.getWishesByWishlistId(wishlistId);

        List<Long> reservedWishIds = new ArrayList<>();
        for (Wish wish : wishes) {
            if (reservationService.isWishReserved(wish.getId())) {
                reservedWishIds.add(wish.getId());
            }
        }

        request.setAttribute("wishlist", wishlist);
        request.setAttribute("wishes", wishes);
        request.setAttribute("reservedWishIds", reservedWishIds);

        request.getRequestDispatcher("/WEB-INF/views/public-wishlist.jsp").forward(request, response);
    }
}