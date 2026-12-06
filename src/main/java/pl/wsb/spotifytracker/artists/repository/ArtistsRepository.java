package pl.wsb.spotifytracker.artists.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.spotifytracker.artists.entity.Artists;

public interface ArtistsRepository extends JpaRepository<Artists, Long> {
}
