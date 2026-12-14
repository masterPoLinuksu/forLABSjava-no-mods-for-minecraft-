package lab5;
import java.util.Queue;
import java.util.List;
import java.util.ArrayList;

public class QueueTask {
    public static void printReverse(Queue<Integer> L) {
        if (L.isEmpty()) {
            throw new IllegalArgumentException("Очередь пуста");
        }
        List<Integer> list = new ArrayList<>(L);

        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }
}
