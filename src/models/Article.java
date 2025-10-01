package models;

public class Article {
    private final int id;
    private final String name;
    private final String text;
    private final int catgeoryId;

    public Article(int id, String name, String text, int catgeoryId) {
        this.id = id;
        this.name = name;
        this.text = text;
        this.catgeoryId = catgeoryId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getText() {
        return text;
    }

    public int getCatgeoryId() {
        return catgeoryId;
    }

    @Override
    public String toString() {
        return  "[name=" + name + "]";
    }
}
