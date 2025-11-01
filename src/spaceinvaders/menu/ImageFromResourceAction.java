package spaceinvaders.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spaceinvaders.ImageSelection;

public class ImageFromResourceAction implements ActionListener {
    private ImageSelection imageSelection;
    private String resourcePath;
    private final String imageType;
    
    public ImageFromResourceAction(ImageSelection imageSelection, String resourcePath, String imageType) {
        this.imageSelection = imageSelection;
        this.resourcePath = resourcePath;
        this.imageType = imageType;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (imageType) {
            case "Shooter":
                imageSelection.setShooterImageFromResource(resourcePath);
                break;
            case "Invader":
                imageSelection.setInvaderImageFromResource(resourcePath);
                break;
            case "Bullet":
                imageSelection.setBulletImageFromResource(resourcePath);
                break;
        }
    }
    
}
