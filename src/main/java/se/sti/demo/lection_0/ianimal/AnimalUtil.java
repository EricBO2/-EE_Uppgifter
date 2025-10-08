package se.sti.demo.lection_0.ianimal;

public class AnimalUtil {

    private Boolean isReptile = false;
    private Boolean isMammal = false;
    AnimalUtil(IAnimal animal) {
        if (animal instanceof IReptile) {
            this.isReptile = true;
        }
        if (animal instanceof IMammal) {
            this.isMammal = true;
        }

    }
}
