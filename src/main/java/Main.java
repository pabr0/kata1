import software.ulpgc.Person;

import java.time.LocalDate;

public class Main {

    static void main() {
        Person juan = new Person("juan", LocalDate.of(2000, 1, 1), 90, 1.85);

        System.out.println(juan.age());
        System.out.println(juan.imc());
    }
}
