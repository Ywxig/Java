import java.util.Random;

// Класс "Камень" - отдельный элемент украшения.
// В классе Decorations камни хранятся в динамическом списке ArrayList<Stone> stones
// (в 1-й лабе вместо него было два массива: stoneCarats и stoneCosts).

public class Stone {

    private static final String[] NAMES = {"Алмаз", "Рубин", "Сапфир", "Изумруд",
                                           "Аметист", "Топаз", "Гранат", "Жемчуг"};
    private static final Random rnd = new Random();

    String name;    // название камня
    double carat;   // вес в каратах
    double cost;    // стоимость (руб)

    //  конструкторы

    // конструктор по умолчанию - поля получают случайные значения
    Stone() {
        name = NAMES[rnd.nextInt(NAMES.length)];
        carat = Math.round((rnd.nextDouble() * 5 + 0.1) * 100) / 100.0;  // от 0.1 до 5.1 карат
        cost = Math.round(rnd.nextDouble() * 100000 + 5000);             // от 5000 до 105000 руб
    }

    // конструктор с параметрами (название камня выбирается случайно)
    Stone(double carat, double cost) {
        this(NAMES[rnd.nextInt(NAMES.length)], carat, cost);
    }

    // конструктор с параметрами
    Stone(String name, double carat, double cost) {
        this.name = name;
        this.carat = carat;
        this.cost = cost;
    }

    // конструктор копирования
    Stone(Stone other) {
        this.name = other.name;
        this.carat = other.carat;
        this.cost = other.cost;
    }

    //  get / set

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getCarat() { return carat; }
    public void setCarat(double carat) { this.carat = carat; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }

    //  ввод с клавиатуры (каждое значение проверяется в do - while внутри read...)

    public void input() {
        name = Decorations.readText("Название камня", 30, false);
        carat = Decorations.readDouble("Вес камня (карат)", 0.01, 1000);
        cost = Decorations.readDouble("Стоимость камня (руб)", 0, 100000000);
    }

    //  вывод

    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return name + ", " + carat + " карат, " + cost + " руб.";
    }
}
