// IDOMA REINHARD
//CIS/SWE/24/008

import java.util.Scanner;

public final class LoopChoices {
    private LoopChoices() {
    }

    public static void main(String[] args) {
        final Scanner input = new Scanner(System.in);
        processArray(new int[] {3, 6, 9});
        countToThree();
        readUntilQuit(input);
        showMenu(input);
    }

    private static void processArray(int[] values) {
        // Enhanced for fits because every element is processed without needing its index.
        for (int value : values) {
            System.out.println("Array value: " + value);
        }
    }

    private static void countToThree() {
        // A for loop keeps the known repetition count and counter together.
        for (int count = 1; count <= 3; count++) {
            System.out.println("Count: " + count);
        }
    }

    private static void readUntilQuit(Scanner input) {
        // A while loop suits input of unknown length, ending when the user types quit.
        System.out.print("Type text (quit to stop): ");
        String text = input.nextLine();
        while (!text.equalsIgnoreCase("quit")) {
            System.out.println("You typed: " + text);
            System.out.print("Type text (quit to stop): ");
            text = input.nextLine();
        }
    }

    private static void showMenu(Scanner input) {
        String choice;
        // A do-while shows the menu at least once before checking whether to exit.
        do {
            System.out.println("Menu: 1) Greet  0) Quit");
            System.out.print("Choose: ");
            choice = input.nextLine();
            if (choice.equals("1")) {
                System.out.println("Hello!");
            }
        } while (!choice.equals("0"));
    }
}