package lab4;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;


public class ListFilter {
    public static <T> List<T> filter(List<T> list, Predicate<T> condition) {
        List<T> result = new ArrayList<>();

        for (T element : list) {
            if (condition.test(element)) {
                result.add(element);
            }
        }
        return result;
    }
}
