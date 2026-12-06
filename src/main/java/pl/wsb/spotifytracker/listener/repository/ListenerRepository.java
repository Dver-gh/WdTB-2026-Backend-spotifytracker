package pl.wsb.spotifytracker.listener.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.spotifytracker.listener.entity.Listener;

import java.util.List;

public interface ListenerRepository extends JpaRepository<Listener, Long> {

    @Query("""
            select distinct l
            from FavoriteTrack f join f.listener l
            where f.playCount >= :minPlays
            order by l.displayHandle
            """)
    List<Listener> listenersWithTrackPlayedAtLeast(@Param("minPlays") int minPlays);
}
