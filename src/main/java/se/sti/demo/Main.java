package se.sti.demo;

import org.w3c.dom.ls.LSOutput;
import se.sti.demo.ianimal.IAnimal;
import se.sti.demo.ianimal.IReptile;

import java.util.List;

public class Main {
    //of finns inte i SDK 8
    List<String> names = List.of("Alice", "Bob", "Charlie");


    public static void main(String[] args) {




        MyRecod mr= new MyRecod("eric",24);
        mr.age();
        //Enhanced switch sats finns inte i SDK8
        int day = 3;
        String result = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Unknown";
        };
        System.out.println(result);
    }
}
