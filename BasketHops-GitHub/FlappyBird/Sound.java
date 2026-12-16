package FlappyBird;

import javax.sound.sampled.*;

final class Sound {
    private final String path;
    private Clip clip;
    private boolean unavailable;

    Sound(String path) { this.path = path; }

    void play() {
        if (unavailable) return;
        try {
            if (clip == null) {
                try (AudioInputStream audio = AudioSystem.getAudioInputStream(
                        Sound.class.getResource("/" + path))) {
                    clip = AudioSystem.getClip();
                    clip.open(audio);
                }
            }
            clip.stop();
            clip.setFramePosition(0);
            clip.start();
        } catch (Exception ex) {
            unavailable = true;
            close();
            System.err.println("Audio unavailable: " + ex.getMessage());
        }
    }

    void close() {
        if (clip != null) clip.close();
        clip = null;
    }
}
