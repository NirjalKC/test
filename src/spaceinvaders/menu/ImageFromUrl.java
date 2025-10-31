package spaceinvaders.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spaceinvaders.ImageSelection;
import javax.swing.*;

public class ImageFromUrl implements ActionListener {
    private ImageSelection imageSelection;
    private String imageType;

    public ImageFromUrl(ImageSelection imageSelection, String imageType) {
        this.imageSelection = imageSelection;
        this.imageType = imageType;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String url = JOptionPane.showInputDialog(null, "Enter URL for the " + imageType + " image:");

        if (url != null && !url.isEmpty()) {
            switch (imageType) {
                case "Shooter":
                    imageSelection.setShooterImageFromUrl(url);
                    break;
                case "Invader":
                    imageSelection.setInvaderImageFromUrl(url);
                    break;
                case "Bullet":
                    imageSelection.setBulletImageFromUrl(url);
                    break;
            }
        }
    }
}