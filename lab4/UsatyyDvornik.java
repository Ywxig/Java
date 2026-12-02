import java.util.Random;

// Дворник с усами: имя, трудолюбие и возраст
public class UsatyyDvornik {
    private static final Random RND = new Random();
    private static final String[] NAMES = {
            "Иван", "Пётр", "Семён", "Гриша", "Афоня",
            "Тихон", "Кузьма", "Фёдор", "Матвей", "Гаврила"
    };

    private String name;
    private int diligence;   // трудолюбие
    private int age;         // возраст

    // Конструктор по умолчанию: все поля заполняются случайно
    public UsatyyDvornik() {
        randomize();
    }

    // Конструктор с параметрами
    public UsatyyDvornik(String name, int diligence, int age) {
        this.name = name;
        this.diligence = diligence;
        this.age = age;
    }

    public final void randomize() {
        name = NAMES[RND.nextInt(NAMES.length)];
        diligence = 1 + RND.nextInt(100);
        age = 18 + RND.nextInt(53);
    }

    public String getName() {
        return name;
    }

    public int getDiligence() {
        return diligence;
    }

    public int getAge() {
        return age;
    }

    // Краткая информация: (имя/труд:28/возр:7)
    public String info() {
        return "(" + name + "/труд:" + diligence + "/возр:" + age + ")";
    }

    public void printInfo() {
        System.out.println(info());
    }

    @Override
    public String toString() {
        return info();
    }
}
