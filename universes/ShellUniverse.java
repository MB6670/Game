import java.util.ArrayList;

public class ShellUniverse implements Universe {

	private boolean complete = false;

	private ArrayList<Background> backgrounds = new ArrayList<Background>();
	private BankBackground background = null;

	private DisplayableSprite player1 = null;
	private DoorSprite door = null;

	private ArrayList<DisplayableSprite> sprites = new ArrayList<DisplayableSprite>();
	private ArrayList<DisplayableSprite> disposalList = new ArrayList<DisplayableSprite>();

	private boolean inDoor = false;

	private double centerX;
	private double centerY;

	private static final double SMOOTHING_FACTOR = 0.03;

	public ShellUniverse() {

		background = new BankBackground();

		backgrounds.add(background);

		player1 = new MMBSprite(
				BankBackground.TILE_HEIGHT * 2,
				BankBackground.TILE_WIDTH * 2);

		door = new DoorSprite(300, 200, 50, 50);

		sprites.add(player1);
		sprites.add(door);
	}

	public double getScale() {
		return 1;
	}

	public double getXCenter() {
		return centerX;
	}

	public double getYCenter() {
		return centerY;
	}

	public void setXCenter(double xCenter) {
		this.centerX = xCenter;
	}

	public void setYCenter(double yCenter) {
		this.centerY = yCenter;
	}

	public boolean isComplete() {
		return complete;
	}

	public void setComplete(boolean complete) {
		this.complete = complete;
	}

	public ArrayList<Background> getBackgrounds() {
		return backgrounds;
	}

	public ArrayList<DisplayableSprite> getSprites() {
		return sprites;
	}

	public boolean centerOnPlayer() {
		return false;
	}

	public void update(Animation animation, long actual_delta_time) {

		for (int i = 0; i < sprites.size(); i++) {
			DisplayableSprite sprite = sprites.get(i);
			sprite.update(this, actual_delta_time);
		}

		if (CollisionDetection.overlaps(player1, door)) {
			if (!inDoor) {
				inDoor = true;
				animation.switchUniverse(MappedBackgroundUniverse.class.toString());
			}
		} else {
			inDoor = false;
		}

		centerX += (player1.getCenterX() - centerX) * SMOOTHING_FACTOR;
		centerY += (player1.getCenterY() - centerY) * SMOOTHING_FACTOR;

		disposeSprites();
	}

	protected void disposeSprites() {

		for (int i = 0; i < sprites.size(); i++) {
			DisplayableSprite sprite = sprites.get(i);

			if (sprite.getDispose()) {
				disposalList.add(sprite);
			}
		}

		for (int i = 0; i < disposalList.size(); i++) {
			sprites.remove(disposalList.get(i));
		}

		disposalList.clear();
	}

	public String toString() {
		return "Bank Universe";
	}
}