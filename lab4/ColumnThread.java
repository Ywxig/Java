// Поток для одного столбца: ищет самого молодого дворника
public class ColumnThread extends Thread {
    private final UsatyyDvornik[] column;
    private final int colIndex;

    public ColumnThread(UsatyyDvornik[] column, int colIndex) {
        this.column = column;
        this.colIndex = colIndex;
    }

    @Override
    public void run() {
        UsatyyDvornik youngest = column[0];
        for (int i = 1; i < column.length; i++) {
            if (column[i].getAge() < youngest.getAge()) {
                youngest = column[i];
            }
        }
        Zhek.addZeleniy(youngest);
        System.out.println("Столбец " + (colIndex + 1) + " -> зелёный " + youngest.info());
    }
}
