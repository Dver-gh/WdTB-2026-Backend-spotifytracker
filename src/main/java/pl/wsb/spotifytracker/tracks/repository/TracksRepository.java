package pl.wsb.spotifytracker.tracks.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.spotifytracker.tracks.entity.Tracks;

public interface TracksRepository extends JpaRepository<Tracks, Long> {
}
