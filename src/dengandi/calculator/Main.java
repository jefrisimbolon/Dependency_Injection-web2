package dengandi.calculator;

public class Main {
    public static void main(String[] args) {
        Calculator add = new Calculator(new Addition());
        add.calculate(10, 5); // Output 15

        Calculator multi = new Calculator(new Multiplication());
        multi.calculate(10, 5); // Output 50
    }
}