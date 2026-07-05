package src;

import javax.sound.sampled.*;
import java.io.File;

public class MusicManager {

    private static Clip currentClip;

    public static void play(String filepath) {
        try {
            if (currentClip != null) {
                currentClip.stop();
                currentClip.close();
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(filepath));
            currentClip = AudioSystem.getClip();
            currentClip.open(audioStream);
            currentClip.loop(Clip.LOOP_CONTINUOUSLY);
            currentClip.start();

        } catch (Exception e) {
            System.out.println("Fehler beim Laden der Musik: " + e.getMessage());
        }
    }

    public static void stop() {
        if (currentClip != null) {
            currentClip.stop();
            currentClip.close();
        }
    }
}