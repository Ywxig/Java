import java.util.ArrayList;

// ЖЭК: матрица дворников и два глобальных вектора
public class Zhek {
    // Единственная на всю программу матрица дворников
    private static UsatyyDvornik[][] dvorniki;

    // Глобальные векторы
    public static final ArrayList<UsatyyDvornik> stakhanovtsy = new ArrayList<>();
    public static final ArrayList<UsatyyDvornik> zelenye = new ArrayList<>();

    public Zhek(int rows, int cols) {
        // Матрица создаётся только один раз, а не в каждом конструкторе
        if (dvorniki == null) {
            dvorniki = new UsatyyDvornik[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    dvorniki[i][j] = new UsatyyDvornik();
                }
            }
        }
    }

    public static UsatyyDvornik[][] getDvorniki() {
        return dvorniki;
    }

    public int rows() {
        return dvorniki.length;
    }

    public int cols() {
        return dvorniki[0].length;
    }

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
