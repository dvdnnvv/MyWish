package com.dasha.mywish.dao;

import com.dasha.mywish.model.Wish;
import com.dasha.mywish.model.Wishlist;


import java.sql.*;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;


public class WishDao {
    private Connection connection;

    public WishDao(Connection connection){
        this.connection = connection;
    }

    public boolean createWish(Wish wish){
        String sql = "insert into wishes (name, description, price, url, priority, comment_for_giver, wishlist_id) values (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, wish.getName());
            statement.setString(2, wish.getDescription());
            if (wish.getPrice() != null){
                statement.setDouble(3, wish.getPrice());
            }else {
                statement.setNull(3, Types.DOUBLE);
            }
            statement.setString(4, wish.getUrl());
            statement.setString(5, wish.getPriority());
            statement.setString(6, wish.getCommentForGiver());
            statement.setLong(7, wish.getWishlistId());

            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;

        }catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Wish> findWishesByWishlistId(Long wishlistId) {
        List<Wish> wishes = new ArrayList<>();
        String sql = "select * from wishes where wishlist_id = ? order by priority desc, name asc";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, wishlistId);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Wish wish = extractWishFromResultSet(resultSet);
                wishes.add(wish);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return wishes;
    }

    // Удалить желание
    public boolean deleteWish(Long wishId) {
        String sql = "delete from wishes where id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, wishId);

            int rowsDeleted = statement.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    private Wish extractWishFromResultSet(ResultSet resultSet) throws SQLException {
        Wish wish = new Wish();
        wish.setId(resultSet.getLong("id"));
        wish.setName(resultSet.getString("name"));
        wish.setDescription(resultSet.getString("description"));

        double price = resultSet.getDouble("price");
        if (!resultSet.wasNull()) {
            wish.setPrice(price);
        }

        wish.setUrl(resultSet.getString("url"));
        wish.setPriority(resultSet.getString("priority"));
        wish.setCommentForGiver(resultSet.getString("comment_for_giver"));
        wish.setWishlistId(resultSet.getLong("wishlist_id"));
        return wish;
    }
    public Wish findWishById(Long wishId) {
        String sql = "select * from wishes where id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, wishId);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return extractWishFromResultSet(resultSet);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
