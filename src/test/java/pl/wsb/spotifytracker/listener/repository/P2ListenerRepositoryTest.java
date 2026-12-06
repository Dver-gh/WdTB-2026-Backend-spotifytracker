package pl.wsb.spotifytracker.listener.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.spotifytracker.listener.entity.Listener;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@Sql("/sql/p2.sql")
class P2ListenerRepositoryTest {

    @Autowired
    private ListenerRepository listeners;

    @Test
    @DisplayName("P2 Którzy słuchacze mają w ulubionych co najmniej jeden utwór odtworzony co najmniej podaną liczbę razy? Każdy raz.")
    void p2ListenersWithFrequentlyPlayedTrack() {
        List<Listener> found = listeners.listenersWithTrackPlayedAtLeast(10);

        assertThat(found).extracting(Listener::getDisplayHandle).containsExactly("damian_fm", "szymon_rx");
    }
}
