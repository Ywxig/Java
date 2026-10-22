import java.io.PrintWriter;
import java.util.Scanner;

// final класс: от Bard наследоваться нельзя
public final class Bard extends Hero implements Performer {
    private int charisma;

    public Bard() {
        super();
    }

    public Bard(String name, int level, int hp, int charisma) {
        super(name, level, hp);
        this.charisma = charisma;
    }

    @Override
    public void randomize() {
        super.randomize();
        charisma = 10 + RND.nextInt(11);
    }

    @Override
    public void input(Scanner sc) {
        super.input(sc);
        System.out.print("Харизма: ");
        charisma = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void writeToFile(PrintWriter out) {
        super.writeToFile(out);
        out.println(";charisma=" + charisma);
    }

    @Override
    public String attack() {
        return name + " язвительно высмеивает врага на " + charisma + " урона";
    }

    @Override
    public String perform() {
        return name + " играет на лютне";
    }

    // Уникальный метод
    public String inspire() {
        return name + " вдохновляет союзников (+" + (charisma / 2) + " к броскам)";
    }
}
