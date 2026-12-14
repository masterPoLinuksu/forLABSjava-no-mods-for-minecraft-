package lab4;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Set;
import java.util.LinkedHashSet;

public class Lab4Main {
    public static void main(String[] args) {
        System.out.println("Задание 1.1"); //box
        Box<Integer> box = new Box<>();
        box.put(3);
        printValue(box);

        System.out.println("Задание 1.2"); //storage
        Storage<Integer> s1 = new Storage<>(null);
        Storage<Integer> s2 = new Storage<>(99);
        Storage<String> s3 = new Storage<>(null);
        Storage<String> s4 = new Storage<>("hello");
        printStorage(s1, 0);
        printStorage(s2, -1);
        printStorage(s3, "default");
        printStorage(s4, "hello world");

        System.out.println("Задание 2.3"); //3d
        Box<Point3D> box1 = new Box<>();
        Box<Object> box2 = new Box<>();
        putPoint(box1);
        putPoint(box2);
        System.out.println(box1);
        System.out.println(box2);

        System.out.println("Задание 3.1"); //function
        List<String> strings = List.of("qwerty", "asdfg", "zx");
        List<Integer> lengths = ListFunction.transform(strings, s -> s.length());
        System.out.println(lengths);

        List<Integer> numbers = List.of(1, -3, 7);
        List<Integer> positive = ListFunction.transform(numbers, n -> Math.abs(n));
        System.out.println(positive);

        List<int[]> arrays = List.of(
                new int[]{2,8,3},
                new int[]{4,9,1},
                new int[]{-5, -2}
        );
        List<Integer> maximus = ListFunction.transform(arrays, a -> {
            int max = a[0];

            for (int n : a) {
                if (n > max) {
                    max = n;
                }
            }
            return max;
        });
        System.out.println(maximus);

        System.out.println("Задание 3.2"); //filter
        List<String> filteredStrings = ListFilter.filter(strings, s -> s.length() >= 3);
        System.out.println(filteredStrings);

        List<Integer> filteredNumbers = ListFilter.filter(numbers, n -> n <= 0);
        System.out.println(filteredNumbers);

        List<int[]> filteredArrays = ListFilter.filter(arrays, a -> {
            for(int n : a){
                if(n > 0) {
                    return false;
                }
            }
            return true;
        });
        for (int[] a : filteredArrays) {
            System.out.println(Arrays.toString(a));
        }

        System.out.println("Задание 3.3"); //reduce
        String combined = ListReduce.reduce(strings, "", (a,b) -> a + b);
        System.out.println(combined);

        Integer sum = ListReduce.reduce(numbers, 0, (a,b) -> a+b);
        System.out.println(sum);

        List<List<Integer>> lists = List.of(
                List.of(1,2,3),
                List.of(4,5),
                List.of(6,7,8,9)
        );
        List<Integer> sizes = ListFunction.transform(lists, l -> l.size());
        Integer total = ListReduce.reduce(sizes, 0, (a,b) -> a + b);
        System.out.println(total);
        List<Integer> empty = List.of();
        Integer emptyResult = ListReduce.reduce(empty, 0, (a, b) -> a + b);
        System.out.println(emptyResult);

        System.out.println("Задание 3.4"); //collect
        List<List<Integer>> grouped = ListCollect.collect(
                numbers,
                () -> List.of(new ArrayList<>(), new ArrayList<>()),
                (group, n) -> {
                    if (n > 0) {
                        group.get(0).add(n);
                    } else if (n < 0) {
                        group.get(1).add(n);
                    }
                }
        );

        System.out.println(grouped);


        List<String> words = List.of("qwerty", "asdfg", "zx", "qw");
        List<List<String>> groupedWords = ListCollect.collect(
                words,
                () -> new ArrayList<>(),
                (group, s) -> {
                    for (List<String> g : group) {
                        if (g.get(0).length() == s.length()) {
                            g.add(s);
                            return;
                        }
                    }
                    List<String> newGroup = new ArrayList<>();
                    newGroup.add(s);
                    group.add(newGroup);
                }
        );

        System.out.println(groupedWords);

        List<String> duplicates = List.of("qwerty", "asdfg", "qwerty", "qw");
        Set<String> unique = ListCollect.collect(
                duplicates,
                () -> new LinkedHashSet<>(),
                (set, s) -> set.add(s)
        );
        System.out.println(unique);
    }

    //вспомогательные
    public static void printValue(Box<Integer> box) {
        System.out.println(box.take());
    }

    public static <T> void printStorage(Storage<T> storage, T alternative) {
        System.out.println(storage.get(alternative));
    }
    public static void putPoint(Box<? super Point3D> box) {
        box.put(new Point3D(1, 2, 3));
    }
}