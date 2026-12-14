package lab5.zad4;

public class Applicant {
    private String surname;
    private String name;
    private int score1;
    private int score2;

    public Applicant(String surname, String name, int score1, int score2) {
        if (surname.isEmpty() || surname.length() > 20 || name.isEmpty() || name.length() > 15) {
            throw new IllegalArgumentException("Некорректно введены имя или фамилия");
        }
        if (score1 < 0 || score1 > 100 || score2 < 0 || score2 > 100) {
            throw new IllegalArgumentException("Некорректное кол-во баллов");
        }
        this.surname = surname;
        this.name = name;
        this.score1 = score1;
        this.score2 = score2;
    }
    public boolean isFailed() {
        return score1 < 30 || score2 < 30;
    }
    @Override
    public String toString() {
        return surname + " " + name;
    }
}
