package lab5;
import lab5.zad1.CachedFraction;
import lab5.zad1.Fraction;
import lab5.zad2.Cat;
import lab5.zad2.Funs;
import lab5.zad2.MeowCounter;
import lab5.zad4.Applicant;
import lab5.zad4.MapTask;
import lab5.zad7_1.Line;
import lab5.zad7_1.Point;
import lab5.zad7_1.Polyline;
import lab5.zad7_1.StreamTask;

import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.io.FileNotFoundException;
import java.util.Set;
import java.util.LinkedList;
import java.util.Queue;

public class Lab5Main {
    public static void main(String[] args) {
        CachedFraction fraction = new CachedFraction(new Fraction(1, 2));

        System.out.println(fraction);
        System.out.println(fraction.getValue());
        System.out.println(fraction.getValue());

        fraction.setNumerator(3);
        System.out.println(fraction);
        System.out.println(fraction.getValue());
        System.out.println(fraction.getValue());

        fraction.setDenominator(4);
        System.out.println(fraction);
        System.out.println(fraction.getValue());
        System.out.println(fraction.getValue());

        System.out.println(new Fraction(3, -4));
        System.out.println(new Fraction(-3, -4));
        System.out.println(new Fraction(-3, 4));

        System.out.println("\nЗадание 2");

        Cat cat = new Cat("Барсик");
        MeowCounter counter = new MeowCounter(cat);

        Funs.meowsCare(counter);

        System.out.println("Кот мяукал " + counter.getCount() + " раз");

        System.out.println("\nЗадание 3");

        List<Integer> L1 = Arrays.asList(1, 1, 2, 3, 4);
        List<Integer> L2 = Arrays.asList(3, 4, 5, 6, 6);

        System.out.println("Первый список: " + L1);
        System.out.println("Второй список: " + L2);

        List<Integer> L = ListTask.symmetricDifference(L1, L2);

        System.out.println("Результат: " + L);

        System.out.println("\nЗадание 4");

        try {
            Map<Integer, Applicant> applicants = MapTask.readApplicants("src/applicants");
            System.out.println("Не допущены к экзаменам:");
            MapTask.printFailed(applicants);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        }
        System.out.println("\nЗадание 5");

        try {
            Set<Character> letters = SetTask.findLetters("src/text");
            System.out.println("Звонкие согласные: " + letters);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        }
        System.out.println("\nЗадание 6");

        Queue<Integer> queue = new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5));

        System.out.println("Исходная очередь: " + queue);
        System.out.print("Обратный порядок: ");

        QueueTask.printReverse(queue);

        System.out.println("\nЗадание 7.1");

        List<Point> points = Arrays.asList(
                new Point(5, -3),
                new Point(1, 2),
                new Point(3, -4),
                new Point(1, 2)
        );

        System.out.println("Исходные точки: " + points);

        Line line = new Line(points.get(0), points.get(1));
        System.out.println(line);

        Polyline polyline = StreamTask.createPolyline(points);
        System.out.println(polyline);

        System.out.println("\nЗадание 7.2");

        try {
            Map<Integer, List<String>> people = PeopleStreamTask.groupPeople("src/people");

            System.out.println(people);

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        }
    }
}