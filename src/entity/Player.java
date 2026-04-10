package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity {

    GamePanel gp;
    KeyHandler keyH;

    public int screenX;
    public int screenY;

    public int hashKey = 0;

    public void Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;

        screenX = gp.screenWidht / 2 - (gp.tileSize / 2);
        screenY = gp.screenHeight / 2 - (gp.tileSize / 2);

        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        DefaultValues();
        getPlayerImage();
    }

    public void DefaultValues() {
        worldX = gp.tileSize * (gp.maxWorldCol / 2);
        worldY = gp.tileSize * (gp.maxWorldRow / 2);
        speed = 4;
        direction = "down";
    }

    public void getPlayerImage() {
        try {
            String ruta = "/res/player/";
            String rCaminando = "Walking sprites/";
            String player = "boy";

            up1 = ImageIO.read(getClass().getResource(ruta + rCaminando + player + "_up_1.png"));
            up2 = ImageIO.read(getClass().getResource(ruta + rCaminando + player + "_up_2.png"));

            down1 = ImageIO.read(getClass().getResource(ruta + rCaminando + player + "_down_1.png"));
            down2 = ImageIO.read(getClass().getResource(ruta + rCaminando + player + "_down_2.png"));

            left1 = ImageIO.read(getClass().getResource(ruta + rCaminando + player + "_left_1.png"));
            left2 = ImageIO.read(getClass().getResource(ruta + rCaminando + player + "_left_2.png"));

            right1 = ImageIO.read(getClass().getResource(ruta + rCaminando + player + "_right_1.png"));
            right2 = ImageIO.read(getClass().getResource(ruta + rCaminando + player + "_right_2.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {

        if (keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed) {

            if (keyH.upPressed == true) {
                direction = "up";
            } else if (keyH.downPressed == true) {
                direction = "down";
            } else if (keyH.leftPressed == true) {
                direction = "left";
            } else if (keyH.rightPressed == true) {
                direction = "right";
            }

            collisionOn = false;
            gp.cChecker.checkTile(this);

            int objetoIndex = gp.cChecker.checkObject(this, true);

            pickUpObject(objetoIndex);

            if (collisionOn == false) {
                switch (direction) {
                    case "up":
                        worldY -= speed;
                        break;
                    case "down":
                        worldY += speed;
                        break;
                    case "left":
                        worldX -= speed;
                        break;
                    case "right":
                        worldX += speed;
                        break;
                }

                spriteCounter++;
                if (spriteCounter > 12) {
                    if (spritenum == 1) {
                        spritenum = 2;
                    } else if (spritenum == 2) {
                        spritenum = 1;
                    }
                    spriteCounter = 0;
                }

            } else {
                spritenum = 1;
            }
        }

    }

    public void pickUpObject(int i) {
        if (i != 999) {
            String objectName = gp.obj[i].name;

            switch (objectName) {
                case "Key":
                    gp.playSE(1);
                    hashKey++;
                    gp.obj[i] = null;
                    gp.ui.showMessage("You got a key!");
                    break;
                case "Door":
                    if (hashKey > 0) {
                        gp.playSE(3);
                        gp.obj[i] = null;
                        hashKey--;
                        gp.ui.showMessage("You openned the door!");
                    } else {

                        gp.ui.showMessage("You need a key!");
                    }
                    break;
                case "Boots":
                    gp.playSE(2);
                    speed += 2;
                    gp.obj[i] = null;
                    gp.ui.showMessage("Speed up!");
                    break;
                case "Chest":
                    gp.ui.gameFinished = true;
                    gp.stopMusic();
                    gp.playSE(4);
                    break;
            }
        }
    }

    public void draw(Graphics2D g2) {

        BufferedImage image = null;

        switch (direction) {
            case "up":
                if (spritenum == 1) {
                    image = up1;
                } else if (spritenum == 2) {
                    image = up2;
                }
                break;
            case "down":
                if (spritenum == 1) {
                    image = down1;
                } else if (spritenum == 2) {
                    image = down2;
                }
                break;
            case "left":
                if (spritenum == 1) {
                    image = left1;
                } else if (spritenum == 2) {
                    image = left2;
                }
                break;
            case "right":
                if (spritenum == 1) {
                    image = right1;
                } else if (spritenum == 2) {
                    image = right2;
                }
                break;
        }

        g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }
}
