package lab5.zad4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class MapTask {
    public static Map<Integer, Applicant> readApplicants(String filename)
        throws FileNotFoundException {
        Map<Integer, Applicant> applicants = new HashMap<>();

        Scanner scanner = new Scanner(new File(filename), "UTF-8");

        int n = scanner.nextInt();
        if (n < 0 || n > 500) {
            scanner.close();
            throw new IllegalArgumentException("Некорректное число абитуриентов");
        }

        for (int i = 1; i <= n; i++) {
            String surname = scanner.next();
            String name = scanner.next();
            int score1 = scanner.nextInt();
            int score2 = scanner.nextInt();

            Applicant applicant = new Applicant(surname, name, score1, score2);
            applicants.put(i, applicant);
        }
        scanner.close();
        return applicants;
    }
    public static void printFailed(Map<Integer, Applicant> applicants) {
        for (Applicant applicant : applicants.values()) {
            if (applicant.isFailed()) {
                System.out.println(applicant);
            }
        }
    }
}
