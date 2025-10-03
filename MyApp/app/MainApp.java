package app;

import model.Person;
import util.StringUtil;
import calculator.Calculator;

public class MainApp {
    public static void main(String[] args) {
        Person p = new Person("ayush", 21);
        p.displayInfo();

        String s = "java programming";
        System.out.println("Capitalize: " + StringUtil.capitalize(s));
        System.out.println("Reversed: " + StringUtil.reverse(s));

        Calculator calc = new Calculator();
        System.out.println("Add: " + calc.add(10,5));
        System.out.println("Sub: " + calc.subtract(10,5));
        System.out.println("Mul: " + calc.multiply(10,5));
        System.out.println("Div: " + calc.divide(10,5));
        System.out.println("24DCS139 Ayush Thummara");
    }
}
