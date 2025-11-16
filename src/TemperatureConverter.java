import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter degrees Celsius: ");
        double C = scanner.nextInt();

        double F = C * 9/5 + 32;
        System.out.print("It will be in Fahrenheit: " + F);
    }
}
