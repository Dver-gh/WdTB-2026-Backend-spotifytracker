package pl.wsb.spotifytracker.ArtistAlbums.repository;

public interface ArtistMusicStats {

    String getArtistName();

    long getReleaseCount();

    long getTrackCount();
}
