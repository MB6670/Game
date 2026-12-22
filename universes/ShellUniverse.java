import java.util.ArrayList;

public class ShellUniverse implements Universe {

	private boolean complete = false;
	private DisplayableSprite player1 = null;
	private ArrayList<DisplayableSprite> sprites = new ArrayList<DisplayableSprite>();
	private ArrayList<Background> backgrounds = new ArrayList<Background>();
	private ArrayList<DisplayableSprite> disposalList = new ArrayList<DisplayableSprite>();
	private DoorSprite door;
	private boolean inDoor = false;

	public ShellUniverse() {

		this.setXCenter(0);
		this.setYCenter(0);

		player1 = new MMBSprite(0, 0);
		door = new DoorSprite(300, 200, 50, 50);

		sprites.add(player1);
		sprites.add(door);

	}

	public double getScale() {
		return 1;
	}

	public double getXCenter() {
		return 0;
	}

	public double getYCenter() {
		return 0;
	}

	public void setXCenter(double xCenter) {
	}

	public void setYCenter(double yCenter) {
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

		disposeSprites();

	}

	protected void disposeSprites() {

		for (int i = 0; i < sprites.size(); i++) {
			DisplayableSprite sprite = sprites.get(i);
			if (sprite.getDispose() == true) {
				disposalList.add(sprite);
			}
		}

		for (int i = 0; i < disposalList.size(); i++) {
			DisplayableSprite sprite = disposalList.get(i);
			sprites.remove(sprite);
		}

		if (disposalList.size() > 0) {
			disposalList.clear();
		}
	}

	public String toString() {
		return "Level 1";
	}
}