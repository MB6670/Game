
import java.awt.Image;
import java.awt.Rectangle;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class MMBBackground implements Background {
	protected static int TILE_WIDTH = 50;
	protected static int TILE_HEIGHT = 50;

	private Image fire;
	private Image wall;
	private Image path;
	private Image ice;
	private Image snow;
	private int maxCols = 0;
	private int maxRows = 0;

	private int map1[][] = null;
	private Image map2 = null;

	public MMBBackground() {
    	
		int[][] level1 = CSVReader.importFromCSV("res/mmb/mappedBackground.csv");
		if (level1 != null) {
			/* Have a look at the referenced CSV file. By itself it is difficult to read, but
			 * there is also an Excel file (i.e. a spreadsheet) in the same subfolder. A spreadsheet
			 * is a natural way to design a complex map1. From Excel (or Sheets) you can export
			 * (or save-as) a spreadsheet as a CSV file. Note the colour coding and the modified
			 * column widths to make the map1 easy to read and edit. 
			 */
			map1 = level1;
		}
		else {
	    	/* If somehow the method fails, the map1 is instead hard-coded. 
			 * This is included here only to demonstrate that it is possible, and that in many cases
			 * it makes more sense to keep your map1 'contained' within the class than implements it.
			 * However, as the # of rows and columns get large, the map1 becomes difficult 
			 * to read and edit 
	    	 */			
			map1 = new int[][] {
				{1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
				{1,0,0,0,0,0,1,0,0,0,0,0,0,0,0,1,3,3,3,3,3,2,2},
				{1,0,0,0,0,0,1,0,1,0,0,1,0,1,0,1,3,3,3,3,3,2,2},
				{1,0,0,0,0,0,1,0,1,0,0,1,0,1,0,0,3,3,3,3,3,2,2},
				{1,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,3,3,3,3,3,2,2},
				{1,0,0,0,0,0,1,0,1,1,0,1,1,0,0,1,3,3,3,3,3,2,2},
				{1,0,0,0,0,0,1,0,0,0,0,0,0,0,0,1,3,3,3,3,3,4,4},
				{1,0,0,0,0,0,1,0,1,0,0,0,0,0,0,1,3,3,3,3,3,4,4},
				{1,0,0,0,0,0,1,1,1,1,0,0,0,1,1,1,3,3,3,3,3,2,2},
				{1,0,0,0,0,0,0,0,0,0,0,0,1,0,0,1,3,3,3,3,3,2,2},
				{1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,3,3,3,3,3,2,2},
				{1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,3,3,3,3,3,2,2},
				{1,1,1,1,1,1,1,1,1,1,1,1,0,0,0,1,3,3,3,3,3,2,2},
				{1,0,0,0,0,1,0,1,0,1,0,1,0,0,1,1,1,1,0,1,1,2,2},
				{1,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,2,2},
				{1,0,0,0,0,1,0,0,1,0,0,1,1,1,1,0,0,1,0,0,1,2,2},
				{1,0,0,0,0,1,0,0,1,0,0,1,0,0,1,0,0,1,0,0,1,2,2},
				{1,1,1,0,0,1,0,0,1,0,0,0,0,0,1,1,1,1,1,1,1,2,2},
				{1,0,0,0,0,1,0,0,1,0,0,0,0,0,0,0,0,0,0,0,1,2,2},
				{1,0,0,0,0,1,0,0,1,0,0,0,0,0,0,0,0,0,0,0,1,2,2},
				{1,0,0,0,0,0,0,0,1,1,1,1,1,1,1,1,1,1,0,0,1,2,2},
				{1,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,2,2},
				{1,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,2,2},
				{1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,2,2}
			};
		}
		try {
			Image level2 = ImageIO.read(new File("res/mmb/front_of_bank.png"));
			if (level2 != null) {
				/* Have a look at the referenced CSV file. By itself it is difficult to read, but
				 * there is also an Excel file (i.e. a spreadsheet) in the same subfolder. A spreadsheet
				 * is a natural way to design a complex map1. From Excel (or Sheets) you can export
				 * (or save-as) a spreadsheet as a CSV file. Note the colour coding and the modified
				 * column widths to make the map1 easy to read and edit.
				 */
				map2 = level2;
			}
		}
		catch (IOException e) {
			System.out.println(e.toString());
		}

		try {
			this.fire = ImageIO.read(new File("res/mmb/fire_tile.jpg"));
			this.wall = ImageIO.read(new File("res/mmb/wall_tile.jpg"));
			this.ice = ImageIO.read(new File("res/mmb/ice_tile.jpg"));
			this.path = ImageIO.read(new File("res/mmb/ground_tile.jpg"));
			this.snow = ImageIO.read(new File("res/mmb/snow.jpg"));
		}
		catch (IOException e) {
			System.out.println(e.toString());
		}

		maxRows = map1.length - 1;
		maxCols = map1[0].length - 1;
	}

	public Tile getTile(int col, int row) {
		Image image = null;

		if (row < 0 || row > maxRows || col < 0 || col > maxCols) {
			image = null;
		} else if (map1[row][col] == 0) {
			image = path;
		} else if (map1[row][col] == 1) {
			image = ice;
		} else if (map1[row][col] == 2) {
			image = fire;
		} else if (map1[row][col] == 3) {
			image = snow;
		} else if (map1[row][col] == 4) {
			image = wall;
		} else {
			image = null;
		}

		int x = (col * TILE_WIDTH);
		int y = (row * TILE_HEIGHT);

		Tile newTile = new Tile(image, x, y, TILE_WIDTH, TILE_HEIGHT, false);

		return newTile;
	}

	public int getCol(double x) {
		int col = 0;
		if (TILE_WIDTH != 0) {
			col = (int) (x / TILE_WIDTH);
			if (x < 0) {
				return col - 1;
			} else {
				return col;
			}
		} else {
			return 0;
		}
	}

	public int getRow(double y) {
		int row = 0;

		if (TILE_HEIGHT != 0) {
			row = (int) (y / TILE_HEIGHT);
			if (y < 0) {
				return row - 1;
			} else {
				return row;
			}
		} else {
			return 0;
		}
	}

	public double getShiftX() {
		return 0;
	}

	public double getShiftY() {
		return 0;
	}

	public void setShiftX(double shiftX) {
		// ignore
	}

	public void setShiftY(double shiftY) {
		// ignore
	}

	public void update(Universe universe, long actual_delta_time) {
		// ignore
	}

	public ArrayList<DisplayableSprite> getBarriers() {
		ArrayList<DisplayableSprite> barriers = new ArrayList<DisplayableSprite>();
		for (int col = 0; col < map1[0].length; col++) {
			for (int row = 0; row < map1.length; row++) {
				if (map1[row][col] == 1) {
					barriers.add(new BarrierSprite(col * TILE_WIDTH, row * TILE_HEIGHT, (col + 1) * TILE_WIDTH,
							(row + 1) * TILE_HEIGHT, false));
				}
			}
		}

		return barriers;
	}

	public double getMinX() {
		return 0;
	}

	public double getMaxX() {
		return (map1[0].length + 1) * TILE_WIDTH;
	}

	public double getMinY() {
		return 0;
	}

	public double getMaxY() {
		return (map1.length + 1) * TILE_HEIGHT;
	}

}
