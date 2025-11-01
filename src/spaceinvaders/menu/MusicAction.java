package spaceinvaders.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MusicAction implements ActionListener {
    private final MusicPlayer musicPlayer;
    private final String musicFilePath;

    public MusicAction(MusicPlayer musicPlayer, String musicFilePath) {
        this.musicPlayer = musicPlayer;
        this.musicFilePath = musicFilePath;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Tell the music player to play the specific file path
        musicPlayer.playMusic(musicFilePath);
    }
}