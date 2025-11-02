package spaceinvaders.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class MusicFromUrlAction implements ActionListener {
    private MusicPlayer musicPlayer;

    public MusicFromUrlAction(MusicPlayer musicPlayer) {
        this.musicPlayer = musicPlayer;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String url = JOptionPane.showInputDialog(null, "Enter URL for the music file (.wav):");
        if (url != null && !url.isEmpty()) {
            new Thread(() -> {
                musicPlayer.playMusicFromUrl(url);
            }).start();
        }
    }
    
}