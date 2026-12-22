import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class MMBSprite implements DisplayableSprite, MovableSprite {
    private static final int VELOCITY = 200;
    private static Image image;
    private double centerX = 0;
    private double centerY = 0;
    private double velocityX;
    private double velocityY;
    private double width = 50;
    private double height = 50;
    private boolean dispose = false;

    public MMBSprite(double centerX, double centerY) {

        this.centerX = centerX;
        this.centerY = centerY;

        if (image == null) {
            try {
                image = ImageIO.read(new File("res/mmb/mmb-sprite.png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public Image getImage() {
        return image;
    }

    public boolean getVisible() {
        return true;
    }

    public void setCenterX(double centerX) {
        this.centerX = centerX;
    }

    public void setCenterY(double centerY) {
        this.centerY = centerY;
    }

    public double getVelocityX() {
        return velocityX;
    }

    public double getVelocityY() {
        return velocityY;
    }

    public void setVelocityX(double pixelsPerSecond) {
        velocityX = pixelsPerSecond;
    }

    public void setVelocityY(double pixelsPerSecond) {
        velocityY = pixelsPerSecond;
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

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public double getCenterX() {
        return centerX;
    }

    public double getCenterY() {
        return centerY;
    }

    public boolean getDispose() {
        return dispose;
    }

    public void setDispose(boolean dispose) {
        this.dispose = dispose;
    }

    public void update(Universe universe, long actual_delta_time) {

        KeyboardInput keyboard = KeyboardInput.getKeyboard();

        double velocityX = 0;
        double velocityY = 0;

        if (keyboard.keyDown(37)) {
            velocityX = -VELOCITY;
        }

        if (keyboard.keyDown(38)) {
            velocityY = -VELOCITY;
        }

        if (keyboard.keyDown(39)) {
            velocityX += VELOCITY;
        }

        if (keyboard.keyDown(40)) {
            velocityY += VELOCITY;
        }

        double deltaX = actual_delta_time * 0.001 * velocityX;
        double deltaY = actual_delta_time * 0.001 * velocityY;

        if (!checkCollisionWithBarrier(universe.getSprites(), deltaX, 0)) {
            this.centerX += deltaX;
        }

        if (!checkCollisionWithBarrier(universe.getSprites(), 0, deltaY)) {
            this.centerY += deltaY;
        }
        checkCollisionWithCoin(universe.getSprites(), 0, 0);

        universe.setXCenter(this.centerX);
        universe.setYCenter(this.centerY);

    }

    private void checkCollisionWithCoin(ArrayList<DisplayableSprite> sprites, double deltaX, double deltaY) {

        for (DisplayableSprite sprite : sprites) {
            if (sprite instanceof CoinSprite) {
                if (CollisionDetection.covers(this.getMinX() + deltaX, this.getMinY() + deltaY,
                        this.getMaxX() + deltaX, this.getMaxY() + deltaY,
                        sprite.getMinX(), sprite.getMinY(),
                        sprite.getMaxX(), sprite.getMaxY())) {
                    sprite.setDispose(true);
                }
            }
        }
    }

    private boolean checkCollisionWithBarrier(ArrayList<DisplayableSprite> sprites, double deltaX, double deltaY) {
        double buffer = 2;

        for (DisplayableSprite sprite : sprites) {
            if (sprite instanceof BarrierSprite) {
                if (CollisionDetection.overlaps(
                        this.getMinX() + deltaX + buffer,
                        this.getMinY() + deltaY + buffer,
                        this.getMaxX() + deltaX - buffer,
                        this.getMaxY() + deltaY - buffer,
                        sprite.getMinX(), sprite.getMinY(),
                        sprite.getMaxX(), sprite.getMaxY())) {
                    return true;
                }
            }
        }
        return false;
    }
}