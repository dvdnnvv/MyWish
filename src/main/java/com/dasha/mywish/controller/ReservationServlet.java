package com.dasha.mywish.controller;

import com.dasha.mywish.dao.ReservationDao;
import com.dasha.mywish.dao.UserDao;
import com.dasha.mywish.dao.WishDao;
import com.dasha.mywish.dao.WishlistDao;
import com.dasha.mywish.model.User;
import com.dasha.mywish.model.Reservation;
import com.dasha.mywish.service.ReservationService;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import java.util.Map;

@WebServlet("/reservations/*")
public class ReservationServlet extends HttpServlet {

    private ReservationService reservationService;

    @Override
    public void init() throws ServletException {
        Connection connection = (Connection) getServletContext().getAttribute("DBConnection");
        ReservationDao reservationDao = new ReservationDao(connection);
        WishDao wishDao = new WishDao(connection);
        WishlistDao wishlistDao = new WishlistDao(connection);
        UserDao userDao = new UserDao(connection);
        this.reservationService = new ReservationService(reservationDao, wishDao, wishlistDao, userDao);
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
            showUserReservations(request, response, user);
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
            createReservation(request, response, user);
        } else if (path.startsWith("/cancel/")) {
            cancelReservation(request, response, user);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showUserReservations(HttpServletRequest request, HttpServletResponse response, User user)
            throws ServletException, IOException {


        Map<String, Object> reservationData = reservationService.getUserReservationsWithDetails(user.getId());

        request.setAttribute("reservations", reservationData.get("reservations"));
        request.setAttribute("wishMap", reservationData.get("wishMap"));
        request.setAttribute("wishlistMap", reservationData.get("wishlistMap"));
        request.setAttribute("userMap", reservationData.get("userMap"));

        request.getRequestDispatcher("/WEB-INF/views/my-reservations.jsp").forward(request, response);
    }

    private void createReservation(HttpServletRequest request, HttpServletResponse response, User user) throws IOException {
        String wishIdStr = request.getParameter("wishId");

        if (wishIdStr == null || wishIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID желания не указан");
            return;
        }

        Long wishId;
        try {
            wishId = Long.parseLong(wishIdStr);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неверный ID желания");
            return;
        }

        if (reservationService.isWishReserved(wishId)) {
            response.sendError(HttpServletResponse.SC_CONFLICT, "Этот подарок уже забронирован");
            return;
        }

        Reservation reservation = new Reservation();
        reservation.setWishId(wishId);
        reservation.setReservedByUserId(user.getId());

        boolean success = reservationService.reserveWish(reservation);

        if (success) {
            String referer = request.getHeader("Referer");
            if (referer != null) {
                response.sendRedirect(referer);
            } else {
                response.sendRedirect(request.getContextPath() + "/wishlists");
            }
        } else {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Не удалось забронировать подарок");
        }
    }

    private void cancelReservation(HttpServletRequest request, HttpServletResponse response, User user) throws IOException {
        String path = request.getPathInfo();
        String reservationIdStr = path.substring("/cancel/".length());

        Long reservationId;
        try {
            reservationId = Long.parseLong(reservationIdStr);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неверный ID бронирования");
            return;
        }

        boolean success = reservationService.cancelReservation(reservationId);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/reservations");
        } else {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Не удалось отменить бронирование");
        }
    }
}