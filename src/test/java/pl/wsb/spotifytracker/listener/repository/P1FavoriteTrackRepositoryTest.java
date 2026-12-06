package pl.wsb.spotifytracker.listener.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.spotifytracker.listener.entity.FavoriteTrack;

import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@Sql("/sql/p1.sql")
class P1FavoriteTrackRepositoryTest {

    @Autowired
    private FavoriteTrackRepository favoriteTracks;

    @Test
    @DisplayName("P1 Jakie ulubione utwory ma słuchacz o podanym pseudonimie? Od najczęściej odtwarzanego.")
    void p1FavoriteTracksOfListener() {
        List<FavoriteTrack> found = favoriteTracks.findByListener_DisplayHandleOrderByPlayCountDesc("damian_fm");

        assertThat(found).hasSize(3);
        assertThat(found).extracting(FavoriteTrack::getPlayCount).isSortedAccordingTo(Comparator.reverseOrder());
        assertThat(found).allSatisfy(f -> assertThat(f.getListener().getDisplayHandle()).isEqualTo("damian_fm"));
    }
}
