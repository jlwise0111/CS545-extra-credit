import java.util.ArrayDeque;
import java.util.Queue;

public class NumberOfRecentCalls {
    Queue<Integer> times;

    public NumberOfRecentCalls() {
        times = new ArrayDeque<>();
    }

    public int ping(int t) {
        times.add(t);

        while (!times.isEmpty() && times.peek() < t - 3000) {
            times.poll();
        }

        return times.size();
    }
}