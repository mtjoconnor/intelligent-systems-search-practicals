package npuzzle;

import search.Node;
import search.NodeFunction;

public class MisplacedTilesHeuristicFunction implements NodeFunction {
	public int evaluate(Node node) {
		Tiles tiles = (Tiles)node.state;
		int misplacedTileCount = 0;
		int width = tiles.getWidth();
		for (int row = 0; row < width; row++)
			for (int column = 0; column < width; column++) {
				int tile = tiles.getTile(row, column);
				int expectedTile = (row == width - 1 && column == width - 1) ? Tiles.EMPTY_TILE : row * width + column + 1;
				if (tile != Tiles.EMPTY_TILE && tile != expectedTile)
					misplacedTileCount++;
			}
		return misplacedTileCount;
	}
}
