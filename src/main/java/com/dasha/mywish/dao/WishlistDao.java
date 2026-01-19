package com.dasha.mywish.dao;

import com.dasha.mywish.model.Wishlist;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WishlistDao {
    private Connection connection;

    public WishlistDao(Connection connection){
        this.connection = connection;
    }

    public boolean createWishlist(Wishlist wishlist){
        String sql = "insert into wishlists (title, description, is_public, user_id) values (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, wishlist.getTitle());
            statement.setString(2, wishlist.getDescription());
            statement.setBoolean(3, wishlist.getIsPublic());
            statement.setLong(4, wishlist.getUserId());
            int rowInserted = statement.executeUpdate();
            return  rowInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return  false;
        }
    }

    public List<Wishlist> findWishlistsByUserId(Long userId){
        List<Wishlist> wishlists = new ArrayList<>();
        String sql = "select * from wishlists where user_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, userId);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()){
                Wishlist wishlist = extractWishListFromResultSet(resultSet);
                wishlists.add(wishlist);
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
        return wishlists;
    }

    private Wishlist extractWishListFromResultSet(ResultSet resultSet) throws SQLException{
        Wishlist wishlist = new Wishlist();
        wishlist.setId(resultSet.getLong("id"));
        wishlist.setTitle(resultSet.getString("title"));
        wishlist.setDescription(resultSet.getString("description"));
        wishlist.setIsPublic(resultSet.getBoolean("is_public"));
        wishlist.setUserId(resultSet.getLong("user_id"));
        return  wishlist;
    }

    public Wishlist findWishlistById(Long wishlistId) {
        String sql = "select * from wishlists where id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, wishlistId);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return extractWishListFromResultSet(resultSet);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
