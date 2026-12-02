// Поток для одного столбца: ищет самого молодого дворника
public class ColumnThread extends Thread {
    private final UsatyyDvornik[][] matrix;
    private final int colIndex;

    public ColumnThread(UsatyyDvornik[][] matrix, int colIndex) {
        this.matrix = matrix;
        this.colIndex = colIndex;
    }

    @Override
    public void run() {
        UsatyyDvornik youngest = matrix[0][colIndex];
        for (int i = 1; i < matrix.length; i++) {
            if (matrix[i][colIndex].getAge() < youngest.getAge()) {
                youngest = matrix[i][colIndex];
            }
        }
        Zhek.addZeleniy(youngest);
        System.out.println("Столбец " + (colIndex + 1) + " -> зелёный " + youngest.info());
    }
}
