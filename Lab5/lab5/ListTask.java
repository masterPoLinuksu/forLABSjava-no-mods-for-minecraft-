package lab5;
import java.util.List;
import java.util.ArrayList;

public class ListTask {
    public static List<Integer> symmetricDifference(List<Integer> L1, List<Integer> L2) {
        List <Integer> L = new ArrayList<>();

        for (Integer element : L1) {
            if (!L2.contains(element) && !L.contains(element)) {
                L.add(element);
            }
        }
        for (Integer element : L2) {
            if (!L1.contains(element) && !L.contains(element)) {
                L.add(element);
            }
        }
        return L;

    }
}
