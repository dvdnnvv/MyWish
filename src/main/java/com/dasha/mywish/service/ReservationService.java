package com.dasha.mywish.service;

import com.dasha.mywish.dao.ReservationDao;
import com.dasha.mywish.dao.UserDao;
import com.dasha.mywish.dao.WishDao;
import com.dasha.mywish.dao.WishlistDao;
import com.dasha.mywish.model.Reservation;
import com.dasha.mywish.model.User;
import com.dasha.mywish.model.Wish;
import com.dasha.mywish.model.Wishlist;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReservationService {
    private ReservationDao reservationDao;
    private WishDao wishDao;
    private WishlistDao wishlistDao;
    private UserDao userDao;

    public ReservationService(ReservationDao reservationDao, WishDao wishDao, WishlistDao wishlistDao, UserDao userDao) {
        this.reservationDao = reservationDao;
        this.wishDao = wishDao;
        this.wishlistDao = wishlistDao;
        this.userDao = userDao;
    }

    public boolean reserveWish(Reservation reservation) {
        if (reservationDao.isWishReserved(reservation.getWishId())) {
            System.out.println("Этот подарок уже забронирован!");
            return false;
        }
        return reservationDao.createReservation(reservation);
    }

    public boolean isWishReserved(Long wishId) {
        return reservationDao.isWishReserved(wishId);
    }

    public List<Reservation> getUserReservations(Long userId) {
        return reservationDao.findReservationsByUserId(userId);
    }

    public boolean cancelReservation(Long reservationId) {
        return reservationDao.deleteReservation(reservationId);
    }


    public Map<String, Object> getUserReservationsWithDetails(Long userId) {
        List<Reservation> reservations = reservationDao.findReservationsByUserId(userId);

        Map<Long, Wish> wishMap = new HashMap<>();
        Map<Long, Wishlist> wishlistMap = new HashMap<>();
        Map<Long, User> userMap = new HashMap<>();

        for (Reservation reservation : reservations) {
            Wish wish = wishDao.findWishById(reservation.getWishId());

            if (wish != null) {
                wishMap.put(reservation.getId(), wish);

                Wishlist wishlist = wishlistDao.findWishlistById(wish.getWishlistId());
                if (wishlist != null) {
                    wishlistMap.put(reservation.getId(), wishlist);

                    User wishlistOwner = userDao.findUserById(wishlist.getUserId());
                    if (wishlistOwner != null) {
                        userMap.put(reservation.getId(), wishlistOwner);
                    }
                }
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("reservations", reservations);
        result.put("wishMap", wishMap);
        result.put("wishlistMap", wishlistMap);
        result.put("userMap", userMap);

        return result;
    }

}
