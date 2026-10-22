import java.io.PrintWriter;
import java.util.Scanner;

public class Wizard extends Hero implements Spellcaster {
    protected int mana;

    public Wizard() {
        super();
    }

    public Wizard(String name, int level, int hp, int mana) {
        super(name, level, hp);
        this.mana = mana;
    }

    @Override
    public void randomize() {
        super.randomize();
        mana = 20 + RND.nextInt(81);
    }

    @Override
    public void input(Scanner sc) {
        super.input(sc);
        System.out.print("Мана: ");
        mana = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void writeToFile(PrintWriter out) {
        super.writeToFile(out);
        out.println(";mana=" + mana);
    }

    @Override
    public String attack() {
        return name + " бьёт посохом на " + level + " урона";
    }

    @Override
    public String castSpell() {
        mana -= 10;
        return name + " кастует заклинание (мана: " + mana + ")";
    }

    // Уникальный метод
    public String fireball() {
        mana -= 25;
        return name + " бросает огненный шар на " + (level * 6) + " урона";
    }
}
