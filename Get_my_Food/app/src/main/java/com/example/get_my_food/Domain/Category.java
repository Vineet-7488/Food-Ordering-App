package com.example.get_my_food.Domain;

public class Category {
    private int id;
    private String ImagePath;
    private String Name;

    public int getId() { return id; }

    public void setId(int id) {
        this.id = id;
    }

    public String getImagePath() {
        return ImagePath;
    }

    public void setImagePath(String imagePath) {
        this.ImagePath = imagePath;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public Category(){

    }
}
