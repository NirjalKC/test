package spaceinvaders.menu;
import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;
import spaceinvaders.GameExceptions;

public class MusicPlayer {
    private Clip clip;
    private boolean isPlaying = false;

    public void playMusic(String musicFilePath) {
        stop();
        try {
            URL url = this.getClass().getResource(musicFilePath);
            if (url == null) {
                throw new IOException("Music file not found: " + musicFilePath);
            }
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY); // Loop the music
            isPlaying = true;
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error playing music: " + e.getMessage());
        }
    }
    public void playMusicFromUrl(String urlString) {
        stop();
        try {
            URL url = new URL(urlString); // Create a URL object directly from the string
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            isPlaying = true;
        } catch (UnsupportedAudioFileException e) {
            GameExceptions.showErrorDialog("Unsupported audio format from URL. Please use a standard WAV format.");
        } catch (IOException | LineUnavailableException e) {
            GameExceptions.showErrorDialog("Error playing music from URL: " + e.getMessage());
        }
    }
        public void stop() {
            if (clip != null) {
                clip.stop();
                clip.close();
                isPlaying = false;
            }
        }
        public boolean isPlaying() {
            return isPlaying;
        }
}

