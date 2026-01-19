package dengandi.calculator;

public class Calculator {
    private Operation operation;

    public Calculator(Operation operation) {
        this.operation = operation;
    }

    public void calculate(int a, int b) {
        System.out.println("Hasil: " + operation.execute(a, b));
    }
}