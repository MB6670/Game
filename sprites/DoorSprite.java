import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class DoorSprite implements DisplayableSprite {

    private double centerX;
    private double centerY;
    private double width;
    private double height;

    private static Image image;

    public DoorSprite(double centerX, double centerY, double width, double height) {
        
        this.centerX = centerX;
        this.centerY = centerY;

        if (image == null) {
            try {
                image = ImageIO.read(new File("res/mmb/door_sprite.png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public Image getImage() {
        return image;
    }

    public boolean getVisible() {
        return false;
    }

    public double getMinX() {
        return centerX - width / 2;
    }

    public double getMaxX() {
        return centerX + width / 2;
    }

    public double getMinY() {
        return centerY - height / 2;
    }

    public double getMaxY() {
        return centerY + height / 2;
    }

    public double getCenterX() {
        return centerX;
    }

    public double getCenterY() {
        return centerY;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public boolean getDispose() {
        return false;
    }

    public void setDispose(boolean dispose) {
    }

    public void update(Universe universe, long actual_delta_time) {
    }
}