package com.dasha.mywish.model;

public class Reservation {
    private Long id;
    private Long wishId;
    private Long reservedByUserId;
    private String reservedAt;

    public Long getId() {
        return id;
    }

    public Long getWishId() {
        return wishId;
    }

    public Long getReservedByUserId() {
        return reservedByUserId;
    }

    public String getReservedAt() {
        return reservedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setWishId(Long wishId) {
        this.wishId = wishId;
    }

    public void setReservedByUserId(Long reservedByUserId) {
        this.reservedByUserId = reservedByUserId;
    }

    public void setReservedAt(String reservedAt) {
        this.reservedAt = reservedAt;
    }
}
