package repository;

import exception.DatabaseOperationException;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PlaylistMediaRepository {

    public void addMediaToPlaylist(int playlistId, int mediaId) {
        String sql = """
            INSERT INTO playlist_media (playlist_id, media_id)
            VALUES (?, ?)
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, playlistId);
            ps.setInt(2, mediaId);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to link media to playlist", e);
        }
    }
}
