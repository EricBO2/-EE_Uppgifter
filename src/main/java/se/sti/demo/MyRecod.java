package se.sti.demo;

//import jakarta.validation.constraints.NotNull;
import javax.validation.constraints.NotNull;
//record finns inte i SDK 8
public record MyRecod (@NotNull String name, int age) {
}
