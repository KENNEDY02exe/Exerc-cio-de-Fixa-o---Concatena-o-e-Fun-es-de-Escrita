package Exemplos;

import java.util.Locale;

public class Exercício_de_fixação {
    public static void main(String[] args) {

        String product1 = "Computer";
        String product2 = "Office Desk";

        int age = 30;
        int code = 5290;
        char gender = 'F';

        double price1 = 2100.0;
        double price2 = 650.50;
        double measue = 53.234567;

        System.out.printf("Products: %s, wich price is $%.2f%n",product1, price1);
        System.out.printf("%s, wich price is $%.2f%n",product2, price2);
        System.out.println();
        System.out.printf("Record: %d years old, code %d and gender: %c%n", age, code, gender);
        System.out.println();
        System.out.printf("Measue with eight decimal place: %.8f%n", measue);
        System.out.printf("Rouded(thee decimal place): %.3f%n", measue);

        Locale.setDefault(Locale.US);
        System.out.printf("US decimal point: %.3f%n", measue);
    }
}
