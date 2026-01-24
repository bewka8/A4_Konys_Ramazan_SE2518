package model;

import exception.InvalidInputException;

public class Song extends Media {

    private String artist;
    private int durationSeconds;

    public Song(int id, String title, String artist, int durationSeconds) {
        super(id, title);
        this.artist = artist;
        this.durationSeconds = durationSeconds;
        validate();
    }

    @Override
    public String getType() {
        return "Song";
    }

    @Override
    public String getDetails() {
        return title + " by " + artist;
    }

    @Override
    public int getDurationSeconds() {
        return durationSeconds;
    }

    @Override
    public void validate() {
        if (artist == null || artist.isBlank()) {
            throw new InvalidInputException("Artist cannot be empty");
        }
        if (durationSeconds <= 0) {
            throw new InvalidInputException("Duration must be positive");
        }
    }
}
