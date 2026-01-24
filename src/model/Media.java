package model;

import exception.InvalidInputException;

public abstract class Media implements Validatable, Playable {

    protected int id;
    protected String title;

    public Media(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public abstract String getType();
    public abstract String getDetails();

    public String display() {
        return getType() + ": " + title;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new InvalidInputException("Title cannot be empty");
        }
        this.title = title;
    }
}
