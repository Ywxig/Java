public class Main {

    public static void main(String[] args) {
        // Матрица создаётся в main и дальше передаётся в потоки
        UsatyyDvornik[][] matrix = new UsatyyDvornik[4][5];
        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = new UsatyyDvornik();
            }
        }

        System.out.println(" Матрица ЖЭК (усатые дворники) \n");
        printMatrix(matrix);

        Zhek.clearVectors();

        System.out.println("\n Запускаем потоки строк (ищут самых трудолюбивых) ");
        RowThread[] rowThreads = new RowThread[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            rowThreads[i] = new RowThread(matrix[i], i);
            rowThreads[i].start();
        }

        System.out.println("\n Запускаем потоки столбцов (ищут самых молодых) ");
        ColumnThread[] colThreads = new ColumnThread[matrix[0].length];
        for (int j = 0; j < matrix[0].length; j++) {
            // Вырезаем столбец j в отдельный массив — ColumnThread работает с одномерным массивом
            UsatyyDvornik[] column = new UsatyyDvornik[matrix.length];
            for (int i = 0; i < matrix.length; i++) {
                column[i] = matrix[i][j];
            }
            colThreads[j] = new ColumnThread(column, j);
            colThreads[j].start();
        }

        // Ждём завершения всех потоков, прежде чем читать глобальные векторы
        try {
            for (RowThread t : rowThreads) {
                t.join();
            }
            for (ColumnThread t : colThreads) {
                t.join();
            }
        } catch (InterruptedException e) {
            System.out.println("Поток был прерван: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        System.out.println("\n Глобальный вектор «стахановцы» ");
        printVector(Zhek.stakhanovtsy);

        System.out.println("\n Глобальный вектор «зелёные» ");
        printVector(Zhek.zelenye);

        // Самый молодой среди стахановцев
        UsatyyDvornik youngestStakhanovets = Zhek.stakhanovtsy.get(0);
        for (UsatyyDvornik d : Zhek.stakhanovtsy) {
            if (d.getAge() < youngestStakhanovets.getAge()) {
                youngestStakhanovets = d;
            }
        }

        // Самый трудолюбивый среди зелёных
        UsatyyDvornik hardestGreen = Zhek.zelenye.get(0);
        for (UsatyyDvornik d : Zhek.zelenye) {
            if (d.getDiligence() > hardestGreen.getDiligence()) {
                hardestGreen = d;
            }
        }

        System.out.println("\n Самый молодой стахановец:");
        System.out.println("  " + youngestStakhanovets.info());

        System.out.println("\n Самый трудолюбивый зелёный юнец:");
        System.out.println("  " + hardestGreen.info());

        System.out.println("\nУРРРААА ! ! ! !");
    }

    private static void printMatrix(UsatyyDvornik[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            StringBuilder line = new StringBuilder();
            for (int j = 0; j < matrix[i].length; j++) {
                line.append(pad(matrix[i][j].info(), 30));
            }
            System.out.println(line);
        }
    }

    private static void printVector(java.util.ArrayList<UsatyyDvornik> vector) {
        for (int i = 0; i < vector.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + vector.get(i).info());
        }
    }

    private static String pad(String text, int width) {
        StringBuilder sb = new StringBuilder(text);
        while (sb.length() < width) {
            sb.append(' ');
        }
        return sb.toString();
    }
}
