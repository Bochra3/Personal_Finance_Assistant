import console.ConsoleApp;
import console.InputHelper;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        InputHelper input = new InputHelper(scanner);

        ConsoleApp app = new ConsoleApp(input);

        app.run();

    }
}