package service;

import model.Media;
import model.Playlist;
import repository.MediaRepository;
import repository.PlaylistMediaRepository;
import repository.PlaylistRepository;

public class PlaylistService {

    private final PlaylistRepository playlistRepo = new PlaylistRepository();
    private final MediaRepository mediaRepo = new MediaRepository();
    private final PlaylistMediaRepository linkRepo = new PlaylistMediaRepository();

    public void createPlaylistWithMedia(Playlist playlist) {
        playlist.validate();
        playlistRepo.create(playlist);
    }

    public void addMediaToPlaylist(int playlistId, Media media) {
        media.validate();
        int mediaId = mediaRepo.create(media);
        linkRepo.addMediaToPlaylist(playlistId, mediaId);
    }
}
