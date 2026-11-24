package noorg.sections;


import java.util.Scanner;

public abstract class AbstractSection {
    protected final Scanner scanner;

    protected AbstractSection(Scanner scanner) {
        this.scanner = scanner;
    }

    public abstract void showMenu();

    public abstract void lifecycle();
}
