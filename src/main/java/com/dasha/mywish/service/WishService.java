package com.dasha.mywish.service;

import com.dasha.mywish.dao.WishDao;
import com.dasha.mywish.model.Wish;

import java.util.List;

public class WishService {

    private WishDao wishDao;

    public WishService(WishDao wishDao) {
        this.wishDao = wishDao;
    }
    public boolean createWish(Wish wish) {
        if (wish.getName() == null || wish.getName().trim().isEmpty()) {
            System.out.println("название желания не может быть пустым");
            return false;
        }
        return wishDao.createWish(wish);
    }
    public List<Wish> getWishesByWishlistId(Long wishlistId) {
        return wishDao.findWishesByWishlistId(wishlistId);
    }
    public boolean deleteWish(Long wishId) {
        return wishDao.deleteWish(wishId);
    }

}
