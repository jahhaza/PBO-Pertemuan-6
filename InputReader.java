import java.util.Scanner;

public class InputReader {
    private Scanner scanner;
    
    public InputReader() {
        scanner = new Scanner(System.in);
    }

    public String getInput() {
        System.out.print("> ");
        return scanner.nextLine().trim();
    }
    
    public String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    public int getNumberInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Harus angka!");
            }
        }
    }
    
    public void waitForEnter() {
        System.out.print("Tekan Enter untuk lanjut...");
        scanner.nextLine();
    }
}