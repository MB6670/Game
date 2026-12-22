
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.Image;

public class BankBackground implements Background {
    protected static int TILE_WIDTH = 50;
	protected static int TILE_HEIGHT = 50;
	
    private static Image map2;

	public BankBackground() {
		if (map2 == null) {
        try {
			map2 = ImageIO.read(new File("res/mmb/front_of_bank.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

	public Image getImage() {
		return map2;
	}

	public double getShiftX() {
		return 0;
	}

	public double getShiftY() {
		return 0;
	}

	public void setShiftX(double shiftX) {
	}

	public void setShiftY(double shiftY) {
	}

	public void update(Universe universe, long actual_delta_time) {
	}
}
