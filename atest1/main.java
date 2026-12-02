abstract class Snusmumric {

    int countOfFarics;
    float[] wightOfFarics;

    static int AllFarics;

    Snusmumric() {
        this.countOfFarics++;
        this.wightOfFarics = new float[]{1.0f, 2.0f, 2.0f};
        Snusmumric.AllFarics++;
    }

    Snusmumric(int countOfFarics) {
        this.countOfFarics = countOfFarics;
        this.wightOfFarics = new float[countOfFarics];
        Snusmumric.AllFarics++;
    }

    Snusmumric(Snusmumric other) {
        this.countOfFarics = other.countOfFarics;
        this.wightOfFarics = new float[countOfFarics];
        for(int i = 0; i < other.countOfFarics; i++){
            this.wightOfFarics[i] = other.wightOfFarics[i];
        }

        Snusmumric.AllFarics++;
    }

    public void setCountOfFarics(int newCount) {
        if (newCount < 0 || newCount == this.countOfFarics) return;

        float[] temp = new float[newCount];
        int toCopy = Math.min(this.countOfFarics, newCount);
        for (int i = 0; i < toCopy; i++) {
            temp[i] = this.wightOfFarics[i];
        }
        this.wightOfFarics = temp;       // полю присваивается новый массив
        this.countOfFarics = newCount;   // размер обновляется в конце
    }

    // public void setFariksCount(int count) {
    //     this.fariksCount = count;
    //     // Arrays.copyOf сам создает новый массив длины count и копирует туда элементы из fariksWeights
    //     this.fariksWeights = Arrays.copyOf(this.fariksWeights, count);
    // }

    public abstract void print();
}

interface Scare {
    public void spin();
}

class Marfufochka extends Snusmumric implements Scare {
    short tail;

    Marfufochka(int countOfFarics, short tail) {
        super(countOfFarics);
        this.tail = tail;
    }

    public void print() {
        System.out.println("hello");
    }

    public void spin() {
        System.out.println("AHHHH SPIIIN!!!");
    }

    public static void main(String[] args) {
        Snusmumric[] ALL = new Snusmumric[3];

        for (int i =0; i < ALL.length; i++) {
            ALL[i] = new Marfufochka(1, (short)4);
        }
        for (Snusmumric s : ALL) {
            s.print();
        }
    }
}
