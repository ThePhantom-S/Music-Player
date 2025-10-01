import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;
import java.util.*;

public class MusicPlayer {
    private static Clip clip;
    private static AudioInputStream audioStream;
    private static List<File> playlist = new ArrayList<>();
    private static int currentSongIndex = 0;
    private static boolean isPaused = false;
    private static long clipTimePosition = 0;

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Get the current project directory
        File projectDir = new File(System.getProperty("user.dir"));
        System.out.println("🎧 Project Directory: " + projectDir.getAbsolutePath());

        // Load all .wav files in the project directory
        File[] files = projectDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".wav"));
        if (files == null || files.length == 0) {
            System.out.println("⚠ No .wav files found in the project directory!");
            return;
        }

        playlist.addAll(Arrays.asList(files));
        loadSong(currentSongIndex);

        String response = "";
        while (!response.equals("Q")) {
            System.out.print("\033[H\033[2J"); // Clear screen
            System.out.flush();

            System.out.println("╔════════════════════════════════════════╗");
            System.out.println("║           🎵 JAVA MUSIC PLAYER         ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.printf("║ Now Playing: %-25s ║\n", playlist.get(currentSongIndex).getName());
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ Commands:                              ║");
            System.out.println("║ P  = ▶ Play                            ║");
            System.out.println("║ PA = ⏸ Pause                           ║");
            System.out.println("║ RS = 🔄 Resume                          ║");
            System.out.println("║ S  = ⏹ Stop                            ║");
            System.out.println("║ R  = 🔁 Reset                           ║");
            System.out.println("║ N  = ⏭ Next Song                       ║");
            System.out.println("║ B  = ⏮ Previous Song                   ║");
            System.out.println("║ V  = 🔊 Volume Control                  ║");
            System.out.println("║ Q  = ❌ Quit                            ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Enter your choice: ");
            response = scanner.nextLine().trim().toUpperCase();

            switch (response) {
                case "P": play(); break;
                case "PA": pause(); break;
                case "RS": resume(); break;
                case "S": stop(); break;
                case "R": reset(); break;
                case "N": nextSong(); break;
                case "B": previousSong(); break;
                case "V": changeVolume(scanner); break;
                case "Q": quit(); break;
                default: System.out.println("⚠ Invalid choice. Please try again.");
            }

            if (!response.equals("Q")) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void loadSong(int index) throws Exception {
        if (clip != null && clip.isOpen()) {
            clip.close();
        }
        audioStream = AudioSystem.getAudioInputStream(playlist.get(index));
        clip = AudioSystem.getClip();
        clip.open(audioStream);
        isPaused = false;
    }

    private static void play() {
        clip.start();
        System.out.println("🎶 Playing...");
    }

    private static void pause() {
        clipTimePosition = clip.getMicrosecondPosition();
        clip.stop();
        isPaused = true;
        System.out.println("⏸ Paused.");
    }

    private static void resume() {
        if (isPaused) {
            clip.setMicrosecondPosition(clipTimePosition);
            clip.start();
            isPaused = false;
            System.out.println("🔄 Resumed.");
        } else {
            System.out.println("⚠ Song is not paused!");
        }
    }

    private static void stop() {
        clip.stop();
        clip.setMicrosecondPosition(0);
        System.out.println("⏹ Stopped.");
    }

    private static void reset() {
        clip.setMicrosecondPosition(0);
        clip.start();
        System.out.println("🔁 Restarted.");
    }

    private static void nextSong() throws Exception {
        currentSongIndex = (currentSongIndex + 1) % playlist.size();
        loadSong(currentSongIndex);
        play();
    }

    private static void previousSong() throws Exception {
        currentSongIndex = (currentSongIndex - 1 + playlist.size()) % playlist.size();
        loadSong(currentSongIndex);
        play();
    }

    private static void changeVolume(Scanner scanner) {
        try {
            FloatControl volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            System.out.print("🔊 Enter volume (-80 to 6): ");
            float volume = Float.parseFloat(scanner.nextLine());
            volumeControl.setValue(volume);
            System.out.println("✅ Volume set to " + volume + " dB");
        } catch (Exception e) {
            System.out.println("⚠ Volume control not supported on this system.");
        }
    }

    private static void quit() {
        clip.close();
        System.out.println("👋 Goodbye!");
    }
}