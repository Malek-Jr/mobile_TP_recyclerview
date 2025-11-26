package com.example.rcyclerviewmovie;

public class Movie {
    private String title;
    private int imgRes;

    public Movie(String title, int imgRes) {
        this.title = title;
        this.imgRes = imgRes;
    }

    public String getTitle() {
        return title;
    }

    public int getImgRes() {
        return imgRes;
    }
}
