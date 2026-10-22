import java.io.PrintWriter;
import java.util.Scanner;

public class Druid extends Hero implements Spellcaster {
    protected int wisdom;

    public Druid() {
        super();
    }

    public Druid(String name, int level, int hp, int wisdom) {
        super(name, level, hp);
        this.wisdom = wisdom;
    }

    @Override
    public void randomize() {
        super.randomize();
        wisdom = 10 + RND.nextInt(11);
    }

    @Override
    public void input(Scanner sc) {
        super.input(sc);
        System.out.print("Мудрость: ");
        wisdom = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void writeToFile(PrintWriter out) {
        super.writeToFile(out);
        out.println(";wisdom=" + wisdom);
    }

    @Override
    public String attack() {
        return name + " хлещет лозами на " + (wisdom + level / 2) + " урона";
    }

    @Override
    public String castSpell() {
        return name + " призывает целебный дождь";
    }

    // Уникальный метод
    public String wildShape() {
        return name + " превращается в медведя";
    }
}
