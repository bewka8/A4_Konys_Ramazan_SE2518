package repository;

import exception.DatabaseOperationException;
import model.Media;
import model.Podcast;
import model.Song;
import utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MediaRepository {

    public int create(Media media) {
        String sql = """
            INSERT INTO media (title, type, artist, host, duration_seconds)
            VALUES (?, ?, ?, ?, ?)
            RETURNING id
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, media.getTitle());

            if (media instanceof Song song) {
                ps.setString(2, "SONG");
                ps.setString(3, song.getDetails().split(" by ")[1]);
                ps.setNull(4, Types.VARCHAR);
                ps.setInt(5, song.getDurationSeconds());
            } else if (media instanceof Podcast podcast) {
                ps.setString(2, "PODCAST");
                ps.setNull(3, Types.VARCHAR);
                ps.setString(4, podcast.getDetails().replace(podcast.getTitle() + " hosted by ", ""));
                ps.setInt(5, podcast.getDurationSeconds());
            }

            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1);

        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to create media", e);
        }
    }

    public List<Media> getAll() {
        List<Media> result = new ArrayList<>();
        String sql = "SELECT * FROM media";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String type = rs.getString("type");

                if ("SONG".equals(type)) {
                    result.add(new Song(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("artist"),
                            rs.getInt("duration_seconds")
                    ));
                } else {
                    result.add(new Podcast(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("host"),
                            rs.getInt("duration_seconds")
                    ));
                }
            }

        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to fetch media", e);
        }

        return result;
    }
}
