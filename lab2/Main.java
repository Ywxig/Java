import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Вектор базового класса: конструкторы без параметров и с параметрами
        ArrayList<Hero> heroes = new ArrayList<>();
        heroes.add(new Warrior());
        heroes.add(new Warrior("Торин", 5, 80, 16));
        heroes.add(new Wizard());
        heroes.add(new Wizard("Гэндальф", 20, 120, 100));
        heroes.add(new Bard());
        heroes.add(new Druid());

        // Ввод одного героя с клавиатуры
        Colorise color = new Colorise();
        color.Yellow();
        System.out.println("Кого создать? 1-Воин 2-Маг 3-Бард 4-Друид");
        color.Reset();
        int choice = sc.nextInt();
        sc.nextLine();

        Hero custom;
        if (choice == 1) custom = new Warrior();
        else if (choice == 2) custom = new Wizard();
        else if (choice == 3) custom = new Bard();
        else custom = new Druid();

        custom.input(sc);
        heroes.add(custom);
        System.out.println("Введи характеристики с клавиатуры:");

        // Векторы интерфейсов
        ArrayList<Spellcaster> casters = new ArrayList<>();
        ArrayList<Performer> performers = new ArrayList<>();

        System.out.println("\n Герои ");
        for (int i = 0; i < heroes.size(); i++) {
            Hero h = heroes.get(i);
            System.out.println(h.info());
            System.out.println("  " + h.attack());

            if (h instanceof Warrior) {
                Warrior w = (Warrior) h;
                System.out.println("  " + w.secondWind());
            }
            if (h instanceof Wizard) {
                Wizard w = (Wizard) h;
                System.out.println("  " + w.fireball());
            }
            if (h instanceof Bard) {
                Bard b = (Bard) h;
                System.out.println("  " + b.inspire());
            }
            if (h instanceof Druid) {
                Druid d = (Druid) h;
                System.out.println("  " + d.wildShape());
            }
            if (h instanceof Spellcaster) {
                casters.add((Spellcaster) h);
            }
            if (h instanceof Performer) {
                performers.add((Performer) h);
            }
        }

        System.out.println("\n Заклинатели ");
        for (int i = 0; i < casters.size(); i++) {
            System.out.println(casters.get(i).castSpell());
        }

        System.out.println("\n Артисты ");
        for (int i = 0; i < performers.size(); i++) {
            System.out.println(performers.get(i).perform());
        }

        // Запись в файл
        try (PrintWriter out = new PrintWriter(new FileWriter("heroes.csv"))) {
            for (int i = 0; i < heroes.size(); i++) {
                heroes.get(i).writeToFile(out);
            }
            System.out.println("\nГерои записаны в heroes.csv");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }

        System.out.println("Всего создано героев: " + Hero.getCount());

        System.out.println("\nУРРРРАААА ! ! ! !");
    }
}
