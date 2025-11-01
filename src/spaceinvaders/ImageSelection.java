package spaceinvaders;

import java.awt.*;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URISyntaxException;
import javax.imageio.ImageIO;

public class ImageSelection {
    private Image shooterImage;
    private Image invaderImage;
    private Image bulletImage;

    public Image getShooterImage() {
        return shooterImage;
    }

    public Image getInvaderImage() {
        return invaderImage;
    }

    public Image getBulletImage() {
        return bulletImage;
    }

    public void setGameImages() {
        setShooterImageFromResource("./resources/ShooterImage.png");
        setInvaderImageFromResource("./resources/InvaderImage.png");
    }

    public void setShooterImageFromResource(String resourcePath) {
        Image img = loadImageFromResource(resourcePath);
        if (img != null){
            this.shooterImage = img;
        } else {
            GameExceptions.showErrorDialog("Failed to load default shooter image: " + resourcePath);
        }

    }

    public void setInvaderImageFromResource(String resourcePath) {

        Image img = loadImageFromResource(resourcePath);
        if (img != null){
            this.invaderImage = img;
        } else {
            GameExceptions.showErrorDialog("Failed to load default invader image: " + resourcePath);
        }

    }
    public void setBulletImageFromResource(String resourcePath) {
        Image img = loadImageFromResource(resourcePath);
        if (img != null){
            this.bulletImage = img;
        } else {
            GameExceptions.showErrorDialog("Failed to load default bullet image: " + resourcePath);
        }
    }

    private Image loadImageFromResource(String resourcePath) {
       //try to load the image from the resource url
        try {
            URL resourceUrl = ImageSelection.class.getResource(resourcePath);
            if (resourceUrl == null) { //throws an exception if the resource is not found
                throw new IOException("Resource not found: " + resourcePath);
            }
            return ImageIO.read(resourceUrl); // Returns the image from the resource url
        } catch (IOException e) { //catches the exception if the image fails to load
            GameExceptions.showErrorDialog("Failed to load resource " + resourcePath + ": " + e.getMessage());
        }
        
        return null; //null if the image fails to load
    }
    public void setShooterImageFromUrl(String url) {
        Image img = loadImageFromUrl(url);
        if (img != null) {
            this.shooterImage = img;
        }
    }

    public void setInvaderImageFromUrl(String url) {
        Image img = loadImageFromUrl(url);
        if (img != null) {
            this.invaderImage = img;
        }
    }

    public void setBulletImageFromUrl(String url) {
        Image img = loadImageFromUrl(url);
        if (img != null) {
            this.bulletImage = img;
        }
    }
    private Image loadImageFromUrl(String urlString) {
        try {
            URI uri = new URI(urlString);
            URL url = uri.toURL();
            return ImageIO.read(url);
        } catch (URISyntaxException e) {
            GameExceptions.showErrorDialog("URL Syntax error for " + urlString + ": " + e.getMessage());
        } catch (MalformedURLException e) {
            GameExceptions.showErrorDialog("Malformed URL for " + urlString + ": " + e.getMessage());
        } catch (IOException e) {
            GameExceptions.showErrorDialog("Failed to load " + urlString + ": " + e.getMessage());
        }
        return null;
    }

    // private static Image loadImage(String imageType, String defaultResourcePath) {
    //     String imageUrl = JOptionPane.showInputDialog(null,
    //             "Enter URL for " + imageType + " image (or leave blank for default):");

    //     // Need to handle case where url is not an image, ie a png or jpeg.
    //     if (imageUrl != null && !imageUrl.isEmpty()) {
    //         try {
    //             URI uri = new URI(imageUrl);
    //             return ImageIO.read(uri.toURL());
    //         } catch (IllegalArgumentException e) {
    //             GameExceptions.showErrorDialog(
    //                     "Illegal Argument " + imageUrl + " : " + e.getMessage()
    //                             + "\nLoading default image instead");
    //         } catch (URISyntaxException e) {
    //             GameExceptions.showErrorDialog(
    //                     "URL Syntax error for " + imageUrl + " : " + e.getMessage()
    //                             + "\nLoading default image instead");
    //         } catch (MalformedURLException e) {
    //             GameExceptions.showErrorDialog(
    //                     "Malformed URL for " + imageUrl + " : " + e.getMessage()
    //                             + "\nLoading default image instead");
    //         } catch (IOException e) {
    //             GameExceptions.showErrorDialog(
    //                     "Failed to load " + imageUrl + " : " + e.getMessage()
    //                             + "\nLoading default image instead");
    //         }
    //     }

    //     // If no URL is provided or URL fails, load the default resource
    //     try {
    //         return ImageIO.read(ImageSelection.class.getResource(defaultResourcePath));
    //     } catch (IOException e) {
    //         GameExceptions.showErrorDialog("Failed to load default " + imageType + " image: " + e.getMessage());
    //     }

    //     return null;
    // }
}
