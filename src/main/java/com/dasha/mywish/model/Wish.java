package com.dasha.mywish.model;

public class Wish {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String url;
    private String priority;
    private String commentForGiver;
    private Long wishlistId;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }

    public String getUrl() {
        return url;
    }
    public String getPriority() {
        return priority;
    }

    public String getCommentForGiver() {
        return commentForGiver;
    }

    public Long getWishlistId() {
        return wishlistId;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
    public void setUrl(String url) {
         this.url = url;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setCommentForGiver(String commentForGiver) {
        this.commentForGiver = commentForGiver;
    }

    public void setWishlistId(Long wishlistId) {
        this.wishlistId = wishlistId;
    }
}
