package software.ulpgc;

import java.time.LocalDate;

public record Person(String name, LocalDate birthday, double weight, double hight) {

    private static final int daysPerYear = 365;

    public int age(){return toYears(LocalDate.now().toEpochDay()-birthday.toEpochDay());}

    private int toYears(long days) {
        return (int)days/daysPerYear;
    }

    public double imc(){return weight/(hight*hight);}
}
