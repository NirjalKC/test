package spaceinvaders.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spaceinvaders.ImageSelection;

public class ImageFromUrl implements ActionListener {
    private ImageSelection imageSelection;
    private String url;

    public ImageFromUrl(ImageSelection imageSelection, String url) {
        this.imageSelection = imageSelection;
        this.url = url;
    }
}