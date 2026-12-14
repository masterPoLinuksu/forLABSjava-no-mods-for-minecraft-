package lab4;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Function;

public class ListFunction {
    public static <T,P> List<P> transform(List<T> list, Function<T,P> function) {
        List<P> result = new ArrayList<>();

        for (T element : list) {
            result.add(function.apply(element));
        }
        return result;
    }
}
