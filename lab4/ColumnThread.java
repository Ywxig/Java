// Поток для одного столбца: ищет самого молодого дворника
public class ColumnThread extends Thread {
    private final int colIndex;

    public ColumnThread(int colIndex) {
        this.colIndex = colIndex;
    }

    @Override
    public void run() {
        UsatyyDvornik[][] matrix = Zhek.getDvorniki();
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
