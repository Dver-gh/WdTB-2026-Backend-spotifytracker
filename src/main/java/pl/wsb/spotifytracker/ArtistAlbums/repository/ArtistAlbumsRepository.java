package pl.wsb.spotifytracker.ArtistAlbums.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.spotifytracker.ArtistAlbums.entity.ArtistAlbums;

import java.util.List;

public interface ArtistAlbumsRepository extends JpaRepository<ArtistAlbums, Long> {

    @Query("""
            select ar.artist_name as artistName, count(a) as releaseCount, sum(a.track_count) as trackCount
            from ArtistAlbums a join a.artist ar
            group by ar.artist_name
            order by sum(a.track_count) desc
            """)
    List<ArtistMusicStats> artistsByOutput();
}
