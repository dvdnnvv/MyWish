package com.dasha.mywish.dao;

import com.dasha.mywish.model.Reservation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDao {
    private Connection connection;

    public ReservationDao(Connection connection) {
        this.connection = connection;
    }

    public boolean createReservation(Reservation reservation) {
        String sql = "insert into reservations (wish_id, reserved_by_user_id) values (?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, reservation.getWishId());
            statement.setLong(2, reservation.getReservedByUserId());

            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<Reservation> findReservationsByUserId(Long userId) {
        List<Reservation> reservations = new ArrayList<>();
        String sql = "select * from reservations where reserved_by_user_id = ? order by reserved_at desc";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, userId);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Reservation reservation = extractReservationFromResultSet(resultSet);
                reservations.add(reservation);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reservations;
    }

    public boolean isWishReserved(Long wishId){
        String sql = "select 1 from reservations where wish_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, wishId);
            ResultSet resultSet = statement.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteReservation(Long reservationId) {
        String sql = "delete from reservations where id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, reservationId);

            int rowsDeleted = statement.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Reservation extractReservationFromResultSet(ResultSet resultSet) throws SQLException {
        Reservation reservation = new Reservation();
        reservation.setId(resultSet.getLong("id"));
        reservation.setWishId(resultSet.getLong("wish_id"));
        reservation.setReservedByUserId(resultSet.getLong("reserved_by_user_id"));
        reservation.setReservedAt(resultSet.getString("reserved_at"));
        return reservation;
    }
}
