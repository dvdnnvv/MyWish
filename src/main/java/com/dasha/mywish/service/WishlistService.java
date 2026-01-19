package com.dasha.mywish.service;

import com.dasha.mywish.dao.WishlistDao;
import com.dasha.mywish.model.Wishlist;

import java.util.List;

public class WishlistService {
    private WishlistDao wishlistDao;

    public WishlistService(WishlistDao wishlistDao){
        this.wishlistDao = wishlistDao;
    }

    public boolean createWishlist(Wishlist wishlist){
        if (wishlist.getTitle() == null ||wishlist.getTitle().trim().isEmpty()){
            System.out.println("Название вишлиста не может быть пустым");
            return false;
        }
        return wishlistDao.createWishlist(wishlist);
    }
    public List<Wishlist> getUserWishlists(Long userId){
        return wishlistDao.findWishlistsByUserId(userId);
    }
    public Wishlist getWishlistById(Long wishlistId) {
        return wishlistDao.findWishlistById(wishlistId);
    }

}
