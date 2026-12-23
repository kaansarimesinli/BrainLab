package components;

import javax.sound.sampled.*;
import java.io.File;

public class AudioManager {

    private volatile Thread player;
    private volatile FloatControl volumeControl;
    private volatile float volume = 1f;

    public void play(String path) {
        Thread t = new Thread(() -> loop(new File(path)));
        t.setDaemon(true);
        player = t;
        t.setPriority(Thread.MAX_PRIORITY);
        t.start();
    }

    private void loop(File file) {
        Thread me = Thread.currentThread();
        AudioFormat format;

        try (AudioInputStream in = AudioSystem.getAudioInputStream(file)) {
            format = in.getFormat();
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        int bufferSize = (int) (format.getFrameRate() * 0.15f) * format.getFrameSize();
        byte[] chunk = new byte[(int) (format.getFrameRate() * 0.02f) * format.getFrameSize()];

        try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
            line.open(format, bufferSize);
            volumeControl = (FloatControl) line.getControl(FloatControl.Type.MASTER_GAIN);
            applyVolume();
            line.start();

            while (player == me) {
                try (AudioInputStream in = AudioSystem.getAudioInputStream(file)) {
                    int n;
                    while (player == me && (n = in.read(chunk)) != -1) {
                        line.write(chunk, 0, n);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setVolume(float value) {
        volume = Math.clamp(value, 0f, 1f);
        applyVolume();
    }

    private void applyVolume() {
        FloatControl control = volumeControl;
        if (control == null) return;

        float dB = (float) (20 * Math.log10(volume));
        control.setValue(Math.clamp(dB, control.getMinimum(), control.getMaximum()));
    }
}