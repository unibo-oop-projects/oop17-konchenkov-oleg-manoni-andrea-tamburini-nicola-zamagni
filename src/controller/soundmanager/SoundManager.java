package controller.soundmanager;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 *
 * Manager of the sound of the game.
 *
 * @author Andrea Manoni
 *
 */
public class SoundManager {

    private final String themeSongPath = SoundManager.class.getResource("/menu_music.mp3").toExternalForm();
    private final String shootingSoundPath = SoundManager.class.getResource("/shoot_sound.mp3").toExternalForm();
    private final String reloadingSoundPath = SoundManager.class.getResource("/gun_reload.mp3").toExternalForm();
    private final String explosionSoundPath = SoundManager.class.getResource("/explosion.mp3").toExternalForm();
    private final String fallingRocksSoundPath = SoundManager.class.getResource("/falling_rocks.mp3").toExternalForm();
    private final String gameMusicSoundPath = SoundManager.class.getResource("/game_music.mp3").toExternalForm();

    private double musicVolume;
    private double soundVolume;

    /**
     *
     * @return sound of projectile shoot
     */
    public MediaPlayer getSoundShoot() {
        final Media media = new Media(shootingSoundPath);
        final MediaPlayer sound = new MediaPlayer(media);
        sound.setVolume(soundVolume);
        return sound;
    }

    /**
     *
     * @return music in the game
     */
    public MediaPlayer getMusicGame() {
        final Media media = new Media(gameMusicSoundPath);
        final MediaPlayer sound = new MediaPlayer(media);
        sound.setVolume(musicVolume);
        return sound;
    }

    /**
     *
     * @return theme sound of the game
     */
    public MediaPlayer getMusicTheme() {
        final Media media = new Media(themeSongPath);
        final MediaPlayer sound = new MediaPlayer(media);
        sound.setVolume(musicVolume);
        return sound;
    }

    /**
     *
     * @return reload sound of the game
     */
    public MediaPlayer getSoundReload() {
        final Media media = new Media(reloadingSoundPath);
        final MediaPlayer sound = new MediaPlayer(media);

        sound.setVolume(soundVolume);
        return sound;
    }

    /**
     *
     * @return explosion sound
     */
    public MediaPlayer getSoundExplosion() {
        final Media media = new Media(explosionSoundPath);
        final MediaPlayer sound = new MediaPlayer(media);

        sound.setVolume(soundVolume);
        return sound;
    }

    /**
     *
     * @return falling rocks sound
     */
    public MediaPlayer getSoundFallingRocks() {
        final Media media = new Media(fallingRocksSoundPath);
        final MediaPlayer sound = new MediaPlayer(media);
        sound.setVolume(soundVolume);
        return sound;
    }

    /**
     *
     * @param soundVolume
     *            soundVolume
     */
    public void setVolumeSound(final double soundVolume) {
        this.soundVolume = soundVolume;
    }

    /**
     *
     * @param musicVolume
     *            musicVolume
     */
    public void setVolumeMusic(final double musicVolume) {
        this.musicVolume = musicVolume;
    }

    /**
     *
     * @return musicVolume
     */
    public double getMusicVolume() {
        return musicVolume;
    }

    /**
     *
     * @return soundVolume
     */
    public double getSoundVolume() {
        return soundVolume;
    }
}
