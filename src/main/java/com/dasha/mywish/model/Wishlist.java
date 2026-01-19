package com.dasha.mywish.model;

public class Wishlist {
    private Long id;
    private String title;
    private String description;
    private Boolean isPublic;
    private Long userId;

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Boolean getIsPublic() {
        return isPublic;
    }

    public Long getUserId() {
        return userId;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setIsPublic(Boolean isPublic) {
        this.isPublic = isPublic;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }


}
