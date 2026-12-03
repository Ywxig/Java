import java.util.ArrayList;

// ЖЭК: глобальные векторы дворников
public class Zhek {
    // Глобальные векторы
    public static final ArrayList<UsatyyDvornik> stakhanovtsy = new ArrayList<>();
    public static final ArrayList<UsatyyDvornik> zelenye = new ArrayList<>();

    // Потоки строк и столбцов добавляют сюда, поэтому методы synchronized
    public static synchronized void addStakhanovets(UsatyyDvornik dvornik) {
        stakhanovtsy.add(dvornik);
    }

    public static synchronized void addZeleniy(UsatyyDvornik dvornik) {
        zelenye.add(dvornik);
    }

    public static synchronized void clearVectors() {
        stakhanovtsy.clear();
        zelenye.clear();
    }
}
