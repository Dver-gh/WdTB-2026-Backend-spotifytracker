package pl.wsb.spotifytracker.ArtistAlbums.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@Sql("/sql/p3.sql")
class P3ArtistAlbumsRepositoryTest {

    @Autowired
    private ArtistAlbumsRepository albums;

    @Test
    @DisplayName("P3 Którzy wykonawcy wydali najwięcej muzyki? Nazwa, liczba wydawnictw, łączna liczba utworów, od największej.")
    void p3ArtistsByOutput() {
        List<ArtistMusicStats> rows = albums.artistsByOutput();

        assertThat(rows).hasSize(2);
        ArtistMusicStats top = rows.get(0);
        assertThat(top.getArtistName()).isEqualTo("The Weeknd");
        assertThat(top.getReleaseCount()).isEqualTo(2);
        assertThat(top.getTrackCount()).isEqualTo(19);
    }
}
