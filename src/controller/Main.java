package controller;

import model.*;
import service.PlaylistService;

public class Main {

    public static void main(String[] args) {

        PlaylistService service = new PlaylistService();

        Playlist playlist = new Playlist(0, "Study Playlist");
        service.createPlaylistWithMedia(playlist);

        Media song = new Song(0, "Numb", "Linkin Park", 185);
        Media podcast = new Podcast(0, "AI Talks", "John", 2400);

        service.addMediaToPlaylist(1, song);
        service.addMediaToPlaylist(1, podcast);

        Media ref = song;
        System.out.println(ref.display());
    }
}
