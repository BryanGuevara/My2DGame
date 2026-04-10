package main;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {

    Clip clip;
    URL soundURL[] = new URL[30];

    public Sound() {
        String ruta = "/res/sound/";

        soundURL[0] = getClass().getResource(ruta + "BlueBoyAdventure.wav");
        soundURL[1] = getClass().getResource(ruta + "coin.wav");
        soundURL[2] = getClass().getResource(ruta + "powerup.wav");
        soundURL[3] = getClass().getResource(ruta + "unlock.wav");
        soundURL[4] = getClass().getResource(ruta + "fanfare.wav");
    }

    public void setFile(int i) {
        try {

            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(ais);

        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public void play() {
        clip.start();
    }

    public void loop() {
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stop() {
        clip.stop();
    }
}
