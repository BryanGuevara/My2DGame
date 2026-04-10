package tiles;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;
import main.GamePanel;

public class TileManager {

    GamePanel gp;
    public Tile[] tile;
    public int mapTileNum[][];

    public void TileManager(GamePanel gp) {
        this.gp = gp;

        tile = new Tile[10];

        mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();
        loadMap("world01.txt");
    }

    public void getTileImage() {

        try {
            String ruta = "/res/tiles/New version/";

            tile[0] = new Tile();
            tile[0].image = ImageIO.read(getClass().getResource(ruta + "grass00.png"));

            tile[1] = new Tile();
            tile[1].image = ImageIO.read(getClass().getResource(ruta + "wall.png"));
            tile[1].collision = true;

            tile[2] = new Tile();
            tile[2].image = ImageIO.read(getClass().getResource(ruta + "water00.png"));
            tile[2].collision = true;

            tile[3] = new Tile();
            tile[3].image = ImageIO.read(getClass().getResource(ruta + "earth.png"));

            tile[4] = new Tile();
            tile[4].image = ImageIO.read(getClass().getResource(ruta + "tree.png"));
            tile[4].collision = true;

            tile[5] = new Tile();
            tile[5].image = ImageIO.read(getClass().getResource(ruta + "grass01.png"));

        } catch (Exception e) {
        }
    }

    public void loadMap(String filePath) {
        try {
            InputStream is = getClass().getResourceAsStream("/res/Map/" + filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            java.util.List<String> lines = new java.util.ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
            br.close();

            int rows = lines.size();
            int cols = lines.get(0).split(" ").length;

            gp.maxWorldRow = rows;
            gp.maxWorldCol = cols;

            mapTileNum = new int[cols][rows];

            for (int row = 0; row < rows; row++) {
                String[] numbers = lines.get(row).split(" ");
                for (int col = 0; col < cols; col++) {
                    mapTileNum[col][row] = Integer.parseInt(numbers[col]);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2) {
        int worldCol = 0;
        int worldRow = 0;

        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {

            int tilenum = mapTileNum[worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;

            if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX
                    && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
                    && worldY + gp.tileSize > gp.player.worldY - gp.player.screenY
                    && worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

                g2.drawImage(tile[tilenum].image, screenX, screenY, gp.tileSize, gp.tileSize, null);

            }
            worldCol++;

            if (worldCol == gp.maxWorldCol) {
                worldCol = 0;
                worldRow++;
            }
        }
    }
}
