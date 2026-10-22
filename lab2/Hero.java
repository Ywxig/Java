import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

// Абстрактный базовый класс
public abstract class Hero {
    public static final int MAX_LEVEL = 20;          // final переменная
    protected static final Random RND = new Random();
    private static int count = 0;                    // static переменная

    protected String name;
    protected int level;
    protected int hp;

    // Конструктор без параметров: заполняет поля случайно
    public Hero() {
        randomize();
        count++;
    }

    // Конструктор с параметрами
    public Hero(String name, int level, int hp) {
        this.name = name;
        this.level = Math.min(level, MAX_LEVEL);
        this.hp = hp;
        count++;
    }

    public void randomize() {
        String[] names = {"Торин", "Лиара", "Гримм", "Эльза", "Борин", "Мирта"};
        name = names[RND.nextInt(names.length)];
        level = 1 + RND.nextInt(MAX_LEVEL);
        hp = 10 + level * (4 + RND.nextInt(6));
    }

    public void input(Scanner sc) {
        System.out.print("Имя: ");
        name = sc.nextLine();
        System.out.print("Уровень: ");
        level = Math.min(sc.nextInt(), MAX_LEVEL);
        System.out.print("HP: ");
        hp = sc.nextInt();
        sc.nextLine();
    }

    // Пишет начало строки; подклассы дописывают свои поля
    public void writeToFile(PrintWriter out) {
        out.print(getClass().getSimpleName() + ";" + name + ";" + level + ";" + hp);
    }

    // По умолчанию герой не попадает ни в какие списки;
    // подклассы переопределяют и добавляют себя куда нужно
    public void register(ArrayList<Spellcaster> casters, ArrayList<Performer> performers) {
    }

    public abstract String attack();                 // абстрактный метод
    public abstract String special();                // особое умение героя

    public final String info() {                     // final функция
        return name + " (lvl " + level + ", HP " + hp + ")";
    }

    public static int getCount() {                   // static функция
        return count;
    }
}
