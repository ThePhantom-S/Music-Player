//Java GUI Music Player
import java.io.File;
import java.util.*;
import javax.sound.sampled.*;

public class MusicPlayer {
    private static Clip clip;
    private static AudioInputStream audioStream;
    private static List<File> playlist = new ArrayList<>();
    private static int currentSongIndex = 0;
    private static boolean isPaused = false;
    private static long clipTimePosition = 0;

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        File projectDir = new File(System.getProperty("user.dir"));
        System.out.println("🎧 Project Directory: " + projectDir.getAbsolutePath());

        File[] files = projectDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".wav"));
        if (files == null || files.length == 0) {
            System.out.println("⚠ No .wav files found in the project directory!");
            scanner.close();
            return;
        }

        playlist.addAll(Arrays.asList(files));
        loadSong(currentSongIndex);

        String response = "";
        while (!response.equalsIgnoreCase("Q")) {
            System.out.print("\033[H\033[2J"); // Clear screen
            System.out.flush();

            showMenu();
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

            if (!response.equalsIgnoreCase("Q")) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void loadSong(int index) throws Exception {
        if (clip != null && clip.isOpen()) clip.close();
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
        } else System.out.println("⚠ Song is not paused!");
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
            float min = volumeControl.getMinimum();
            float max = volumeControl.getMaximum();

            System.out.print("🔊 Enter volume (0% - 100%): ");
            int percent = Integer.parseInt(scanner.nextLine());
            if (percent < 0) percent = 0;
            if (percent > 100) percent = 100;

            float volumeDb = min + (max - min) * (percent / 100f);
            volumeControl.setValue(volumeDb);

            System.out.println("✅ Volume set to " + percent + "%");
        } catch (Exception e) {
            System.out.println("⚠ Volume control not supported on this system.");
        }
    }

    private static void quit() {
        clip.close();
        System.out.println("👋 Goodbye!");
    }

    // ----- MODERN TABLE-STYLE MENU -----
    private static void showMenu() {
        String songName = playlist.get(currentSongIndex).getName();

        System.out.println("\n🎵 JAVA MUSIC PLAYER\n");
        System.out.println("Now Playing: " + songName + "\n");

        String format = "%-5s | %-20s%n"; // Key column + Action column
        System.out.println("─────────────────────────────");
        System.out.printf(format, "Key", "Action");
        System.out.println("─────────────────────────────");

        System.out.printf(format, "P", "▶ Play");
        System.out.printf(format, "PA", "⏸ Pause");
        System.out.printf(format, "RS", "🔄 Resume");
        System.out.printf(format, "S", "⏹ Stop");
        System.out.printf(format, "R", "🔁 Reset");
        System.out.printf(format, "N", "⏭ Next Song");
        System.out.printf(format, "B", "⏮ Previous Song");
        System.out.printf(format, "V", "🔊 Volume Control");
        System.out.printf(format, "Q", "❌ Quit");

        System.out.println("─────────────────────────────");
    }
}
