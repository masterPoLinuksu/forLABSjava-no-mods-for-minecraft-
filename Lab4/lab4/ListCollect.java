package lab4;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.BiConsumer;

public class ListCollect {
    public static <T, P> P collect(List<T> list, Supplier<P> creator, BiConsumer<P,T> action){
        P result = creator.get();
        for (T element : list){
            action.accept(result, element);
        }
        return result;
    }
}
