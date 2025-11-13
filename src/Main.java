import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;


public class Main {

    public static void main(String[] args) {

        Punto punto1 = new Punto("x", 5);
        Punto punto2 = new Punto("y", 6);

        Map<String, Punto> punto = new HashMap<>();
        punto.put("Punto1", punto1);
        punto.put("Punto2", punto2);


        System.out.println("HashMap originale:");
        System.out.println(punto);





    }
}