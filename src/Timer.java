import java.time.Duration;

/** Countdown timer with a progress bar for the terminal. */
public final class Timer {

    private static final int BAR_WIDTH = 30;

    public static void main(String[] args) throws InterruptedException {
        if (args.length == 0) {
            System.out.println("Usage: java Timer <duration> [label]");
            System.out.println("Examples: 45s, 5m, 1h30m");
            System.exit(1);
        }

        Duration total;
        try {
            total = DurationParser.parse(args[0]);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.exit(1);
            return;
        }

        String label = args.length > 1 ? args[1] : "Timer";
        run(total, label);
    }

    /** Measures against a fixed end time, so small sleep delays do not add up. */
    private static void run(Duration total, String label) throws InterruptedException {
        long totalNanos = total.toNanos();
        long end = System.nanoTime() + totalNanos;

        long left;
        while ((left = end - System.nanoTime()) > 0) {
            print(label, left, totalNanos);
            Thread.sleep(Math.min(200, left / 1_000_000 + 1));
        }
        print(label, 0, totalNanos);
        System.out.println("\nTime's up!\u0007");
    }

    private static void print(String label, long left, long total) {
        int filled = (int) (BAR_WIDTH * (total - left) / total);
        String bar = "#".repeat(filled) + "-".repeat(BAR_WIDTH - filled);
        long seconds = (left + 999_999_999) / 1_000_000_000;
        System.out.printf("\r%s [%s] %s ", label, bar, clock(seconds));
        System.out.flush();
    }

    private static String clock(long seconds) {
        return String.format("%02d:%02d:%02d", seconds / 3600, seconds / 60 % 60, seconds % 60);
    }
}
