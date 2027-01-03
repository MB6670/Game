import java.util.ArrayList;
import java.util.Random;

public class MappedBackgroundUniverse implements Universe {

	private boolean complete = false;
	private MMBBackground background = null;
	private ArrayList<Background> backgrounds = null;
	private DisplayableSprite player1 = null;
	private ArrayList<DisplayableSprite> sprites = new ArrayList<DisplayableSprite>();
	private ArrayList<DisplayableSprite> barriers = null;
	private double xCenter = 0;
	private double yCenter = 0;

	private int score = 0;
	private long spawnTimer = 0;
	private final long SPAWN_INTERVAL = 10000; // Spawns a coin every 10 seconds
	private Random random = new Random();

	private int[][] map = {
		{1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,
		1,0,0,0,0,0,1,0,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,1,
        1,0,0,0,0,0,1,0,2,0,0,2,0,2,0,1,0,0,0,0,0,0,0,1,
		1,0,0,0,0,0,0,0,2,0,0,2,0,2,0,0,0,0,0,0,0,0,0,1,
		1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,
		1,0,0,0,0,0,0,0,2,2,0,2,0,0,0,1,0,0,0,0,0,0,0,1,
		1,1,1,1,1,1,1,0,0,0,0,2,0,0,0,1,0,0,0,0,0,4,4,1,
		1,0,0,0,0,0,1,0,0,0,0,0,0,0,0,1,0,0,0,0,0,4,4,1,
		1,0,0,0,0,0,1,1,1,1,0,0,0,1,1,1,0,0,0,0,0,0,0,1,
		1,0,0,0,0,0,0,0,0,0,0,0,1,0,0,1,0,0,0,0,0,0,0,1,
		1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,1,
		1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,1,
		1,1,1,1,1,1,1,1,1,1,1,1,0,0,0,1,0,0,0,0,0,0,0,1,
		1,0,0,0,0,1,0,1,0,1,0,1,0,0,1,1,1,1,0,1,1,0,0,1,
		1,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,1,
		1,0,0,0,0,1,0,0,1,0,0,1,1,1,1,0,0,1,0,0,1,0,0,1,
		1,0,0,0,0,1,0,0,1,0,0,1,0,0,1,0,0,1,0,0,1,0,0,1,
		1,1,1,0,0,1,0,0,1,0,0,0,0,0,1,1,1,1,1,1,1,0,0,1,
		1,0,0,0,0,1,0,0,1,0,0,0,0,0,0,0,0,0,0,0,1,0,0,1,
		1,0,0,0,0,1,0,0,1,0,0,0,0,0,0,0,0,0,0,0,1,0,0,1,
		1,0,0,0,0,0,0,0,1,1,1,1,1,1,1,1,1,1,0,0,1,0,0,1,
		1,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,1,
		1,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,1,
		1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,0,0,1}
	};

	public MappedBackgroundUniverse() {
		background = new MMBBackground();
		barriers = ((MMBBackground) background).getBarriers();
		backgrounds = new ArrayList<Background>();
		backgrounds.add(background);

		player1 = new MMBSprite(MMBBackground.TILE_HEIGHT * 2, MMBBackground.TILE_WIDTH * 2);

		sprites.add(player1);
		sprites.addAll(barriers);
	}

	public int getScore() {
		return score;
	}

	public void addScore(int points) {
		this.score += points;
	}

	public double getScale() {
		return 1.3;
	}

	public double getXCenter() {
		return this.xCenter;
	}

	public double getYCenter() {
		return this.yCenter;
	}

	public void setXCenter(double xCenter) {
		this.xCenter = xCenter;
	}

	public void setYCenter(double yCenter) {
		this.yCenter = yCenter;
	}

	public boolean isComplete() {
		return complete;
	}

	public void setComplete(boolean complete) {
		this.complete = complete;
	}

	@Override
	public ArrayList<Background> getBackgrounds() {
		return backgrounds;
	}

	public DisplayableSprite getPlayer1() {
		return player1;
	}

	public ArrayList<DisplayableSprite> getSprites() {
		return sprites;
	}

	public boolean centerOnPlayer() {
		return true;
	}

	public void update(Animation animation, long actual_delta_time) {
		if (KeyboardInput.getKeyboard().keyDownOnce(27)) {
			complete = true;
		}
		
		spawnTimer += actual_delta_time;
		if (spawnTimer >= SPAWN_INTERVAL) {
			spawnTimer = 0;
			spawnCoin();
		}
		
		for (int i = 0; i < sprites.size(); i++) {
			DisplayableSprite sprite = sprites.get(i);
			sprite.update(this, actual_delta_time);
		}
		
		for (int i = sprites.size() - 1; i >= 0; i--) {
			if (sprites.get(i).getDispose()) {
				sprites.remove(i);
			}
		}
	}

	private void spawnCoin() {
		int rows = map.length;    // 24
		int cols = map[0].length; // 23

		for (int attempts = 0; attempts < 50; attempts++) {
			int randomRow = random.nextInt(rows);
			int randomCol = random.nextInt(cols);

			// Skip tile 1 (barriers) and tile 2 (borders)
			if (map[randomRow][randomCol] == 1 || map[randomRow][randomCol] == 2) {
				continue;
			}

			double spawnX = (randomCol * MMBBackground.TILE_WIDTH) + (MMBBackground.TILE_WIDTH / 2.0);
			double spawnY = (randomRow * MMBBackground.TILE_HEIGHT) + (MMBBackground.TILE_HEIGHT / 2.0);

			CoinSprite newCoin = new CoinSprite(spawnX, spawnY);

			// Double-check that the coin doesn't overlap any barrier sprite
			boolean hitsBarrier = false;
			for (DisplayableSprite barrier : barriers) {
				if (CollisionDetection.overlaps(newCoin, barrier)) {
					hitsBarrier = true;
					break;
				}
			}

			if (!hitsBarrier) {
				sprites.add(newCoin);
				return; // Valid spot found, stop searching
			}
		}
	}
	public String toString() {
		return "Inside of Bank";
	}
}