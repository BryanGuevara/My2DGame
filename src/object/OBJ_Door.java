package object;

import java.io.IOException;
import javax.imageio.ImageIO;

public class OBJ_Door extends SuperObjects {

    public OBJ_Door() {
        name = "Door";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/res/Object/door.png"));
        } catch (IOException e) {
        }
        Collision = true;
    }
}
