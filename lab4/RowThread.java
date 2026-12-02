// Поток для одной строки: ищет самого трудолюбивого дворника
public class RowThread extends Thread {
    private final UsatyyDvornik[] row;
    private final int rowIndex;

    public RowThread(UsatyyDvornik[] row, int rowIndex) {
        this.row = row;
        this.rowIndex = rowIndex;
    }

    @Override
    public void run() {
        UsatyyDvornik best = row[0];
        for (int i = 1; i < row.length; i++) {
            if (row[i].getDiligence() > best.getDiligence()) {
                best = row[i];
            }
        }
        Zhek.addStakhanovets(best);
        System.out.println("Строка " + (rowIndex + 1) + " -> стахановец " + best.info());
    }
}
