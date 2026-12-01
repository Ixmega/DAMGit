import java.util.Arrays;

public class MainComparable {
    static void main(String[] args) {
        Corredor[] corredores = {
                new Corredor("Pepe", 12.7),
                new Corredor("Laura", 11.4),
                new Corredor("Carlos", 13.2),
                new Corredor("Ana", 10.9),
                new Corredor("Javier", 14.1)
        };

        Arrays.sort(corredores);
        System.out.println(Arrays.toString(corredores));
    }
}
