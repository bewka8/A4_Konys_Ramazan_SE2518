package model;

import exception.InvalidInputException;
import java.util.ArrayList;
import java.util.List;

public class Playlist implements Validatable {

    private int id;
    private String name;
    private List<Media> mediaList = new ArrayList<>();

    public Playlist(int id, String name) {
        this.id = id;
        this.name = name;
        validate();
    }

    public void addMedia(Media media) {
        mediaList.add(media);
    }

    public int getTotalDuration() {
        return mediaList.stream()
                .mapToInt(Media::getDurationSeconds)
                .sum();
    }

    @Override
    public void validate() {
        if (name == null || name.isBlank()) {
            throw new InvalidInputException("Playlist name cannot be empty");
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
