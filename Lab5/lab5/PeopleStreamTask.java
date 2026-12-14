package lab5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PeopleStreamTask {
    public static Map<Integer, List<String>> groupPeople(String filename) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File(filename), "UTF-8");
        List<String> lines = new ArrayList<>();

        while (scanner.hasNextLine()) {
            lines.add(scanner.nextLine());
        }
        scanner.close();

        return lines.stream()
                .map(line -> line.split(":", -1))
                .map(parts -> {
                String name = parts[0].toLowerCase();
                parts[0] = name.substring(0,1).toUpperCase() + name.substring(1);
                return parts;
                })
                .filter(parts -> parts.length == 2 && !parts[1].isEmpty())
                .collect(Collectors.groupingBy(
                        parts -> Integer.parseInt(parts[1]),
                        Collectors.mapping(parts -> parts[0], Collectors.toList())

                ));
    }
}