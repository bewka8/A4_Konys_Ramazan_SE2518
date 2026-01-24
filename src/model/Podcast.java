package model;

import exception.InvalidInputException;

public class Podcast extends Media {

    private String host;
    private int durationSeconds;

    public Podcast(int id, String title, String host, int durationSeconds) {
        super(id, title);
        this.host = host;
        this.durationSeconds = durationSeconds;
        validate();
    }

    @Override
    public String getType() {
        return "Podcast";
    }

    @Override
    public String getDetails() {
        return title + " hosted by " + host;
    }

    @Override
    public int getDurationSeconds() {
        return durationSeconds;
    }

    @Override
    public void validate() {
        if (host == null || host.isBlank()) {
            throw new InvalidInputException("Host cannot be empty");
        }
        if (durationSeconds <= 0) {
            throw new InvalidInputException("Duration must be positive");
        }
    }
}
