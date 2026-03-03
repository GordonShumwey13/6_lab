import java.util.ArrayDeque;
import java.util.Queue;

public class Main {

    public static void main(String[] args) {
        run();
    }

    private static void run() {

        Queue<Computer> queue = new ArrayDeque<>();

        queue.add(new Computer("HP", 8));
        queue.add(new Computer("Dell", 16));
        queue.add(new Computer("Lenovo", 32));

        queue.poll();

        queue.forEach(System.out::println);

        int totalRam = queue.stream()
                .mapToInt(Computer::computerRam)
                .sum();

        System.out.println("Загальний обсяг пам'яті: " + totalRam + " GB");
    }
}