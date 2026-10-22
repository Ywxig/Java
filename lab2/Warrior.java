import java.io.PrintWriter;
import java.util.Scanner;

public class Warrior extends Hero {
    protected int strength;

    public Warrior() {
        super();
    }

    public Warrior(String name, int level, int hp, int strength) {
        super(name, level, hp);
        this.strength = strength;
    }

    @Override
    public void randomize() {
        super.randomize();
        strength = 8 + RND.nextInt(13);
    }

    @Override
    public void input(Scanner sc) {
        super.input(sc);
        System.out.print("Сила: ");
        strength = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void writeToFile(PrintWriter out) {
        super.writeToFile(out);
        out.println(";strength=" + strength);
    }

    @Override
    public String attack() {
        return name + " бьёт мечом на " + (strength + level) + " урона";
    }

    // Уникальный метод
    public String secondWind() {
        hp += level;
        return name + " переводит дух и восстанавливает " + level + " HP";
    }
}
