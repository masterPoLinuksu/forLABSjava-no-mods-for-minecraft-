package lab4;
import java.util.List;
import java.util.function.BinaryOperator;

public class ListReduce {
        public static <T> T reduce(List<T> list, T initial, BinaryOperator<T> operation) {
            T result = initial;

            for (T element : list) {
                result = operation.apply(result, element);
            }
            return result;
        }
}
