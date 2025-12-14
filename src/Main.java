import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Car{
    String brand;
    Car(String brand){
        this.brand = brand;
    }
}

public class Main {
    public static void main(String[] args) {


        List<String> list = new ArrayList<>();

        list.add("Akshay");
        list.add("Vignesh");
        list.add("Rohan");

        for(String l: list){
            System.out.println(l);
        }

        System.out.println("==== ALL Cars === ");
         Car car1 = new Car("Audi");
         Car car2 = new Car("Toyota");

         List<Car> cars = new ArrayList<>();

         cars.add(car1);
         cars.add(car2);

         for(Car c : cars){
             System.out.println(c.brand);
         }

        }

    }
