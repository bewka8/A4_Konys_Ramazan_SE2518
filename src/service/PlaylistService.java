package service;

import model.Playlist;
import repository.PlaylistRepository;

public class PlaylistService {

    private final PlaylistRepository repository = new PlaylistRepository();

    public void createPlaylist(Playlist playlist) {
        playlist.validate();
        repository.create(playlist);
    }
}
