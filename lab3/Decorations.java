import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;

// Класс "Ювелирное украшение" (из 1-й лабы, доработан для 3-й).
// Камни теперь хранятся в динамическом списке ArrayList<Stone>.

public class Decorations {

    // статическое поле - сколько украшений всего создано
    static int totalCreated = 0;

    // один BufferedReader на всю программу, чтобы не создавать новый при каждом вводе
    private static final BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

    // обязательные поля
    String type;            // вид украшения
    byte metalCount;        // число металлов
    float[] metalWeights;   // вес каждого металла
    ArrayList<Stone> stones; // камни (динамический список объектов Stone)

    // необязательные поля
    int uniqueNumber;
    String ownerName;

    //  конструкторы

    // конструктор по умолчанию
    Decorations() {
        this.type = "Кольцо";
        this.metalCount = 1;
        this.metalWeights = new float[]{10.0f};
        this.stones = new ArrayList<>();
        this.stones.add(new Stone("Алмаз", 1.0, 10000.0));
        this.uniqueNumber = 0;
        this.ownerName = "Неизвестно";
        totalCreated++;
    }

    // конструктор с параметрами (с владельцем, без явного stoneCount)
    Decorations(String type, byte metalCount,
                float[] metalWeights, ArrayList<Stone> stones,
                int uniqueNumber, String ownerName) {
        this.type = type;
        this.metalCount = metalCount;
        this.metalWeights = copyFloatArray(metalWeights, metalCount);
        this.stones = copyStones(stones, stones == null ? 0 : stones.size());
        this.uniqueNumber = uniqueNumber;
        this.ownerName = ownerName;
        totalCreated++;
    }

    // конструктор с параметрами (с владельцем и stoneCount)
    Decorations(String type, byte metalCount, short stoneCount,
                float[] metalWeights, ArrayList<Stone> stones,
                int uniqueNumber, String ownerName) {
        this.type = type;
        this.metalCount = metalCount;
        this.metalWeights = copyFloatArray(metalWeights, metalCount);
        this.stones = copyStones(stones, stoneCount);
        this.uniqueNumber = uniqueNumber;
        this.ownerName = ownerName;
        totalCreated++;
    }

    // конструктор с параметрами (без владельца, без явного stoneCount)
    Decorations(String type, byte metalCount,
                float[] metalWeights, ArrayList<Stone> stones, int uniqueNumber) {
        this(type, metalCount, metalWeights, stones, uniqueNumber, "Неизвестно");
    }

    // конструктор с параметрами (без владельца и с stoneCount)
    Decorations(String type, byte metalCount, short stoneCount,
                float[] metalWeights, ArrayList<Stone> stones, int uniqueNumber) {
        this(type, metalCount, stoneCount, metalWeights, stones, uniqueNumber, "Неизвестно");
    }

    // перегрузки для массива Stone[]
    Decorations(String type, byte metalCount, short stoneCount,
                float[] metalWeights, Stone[] stoneArray,
                int uniqueNumber, String ownerName) {
        this.type = type;
        this.metalCount = metalCount;
        this.metalWeights = copyFloatArray(metalWeights, metalCount);
        this.stones = copyStones(stoneArray, stoneCount);
        this.uniqueNumber = uniqueNumber;
        this.ownerName = ownerName;
        totalCreated++;
    }

    Decorations(String type, byte metalCount, short stoneCount,
                float[] metalWeights, Stone[] stoneArray, int uniqueNumber) {
        this(type, metalCount, stoneCount, metalWeights, stoneArray, uniqueNumber, "Неизвестно");
    }

    // конструктор копирования
    Decorations(Decorations other) {
        this(other.type, other.metalCount, other.metalWeights,
             other.stones, other.uniqueNumber, other.ownerName);
    }

    // конструктор, читающий поля из файла
    Decorations(String fileName) {
        this();   // сначала значения по умолчанию (тут же totalCreated++)
        try {
            loadFromFile(fileName);
        } catch (DecorationsException e) {
            DecorationsException.fileNotLoaded(e);
        }
    }

    // вспомогательные функции копирования массивов
    private static float[] copyFloatArray(float[] src, int n) {
        float[] result = new float[n];
        for (int i = 0; i < n && src != null && i < src.length; i++) {
            result[i] = src[i];
        }
        return result;
    }

    private static ArrayList<Stone> copyStones(ArrayList<Stone> src, int n) {
        ArrayList<Stone> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (src != null && i < src.size() && src.get(i) != null) {
                result.add(new Stone(src.get(i)));
            } else {
                result.add(new Stone());   // если камня не хватило - случайный
            }
        }
        return result;
    }

    private static ArrayList<Stone> copyStones(Stone[] src, int n) {
        ArrayList<Stone> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (src != null && i < src.length && src[i] != null) {
                result.add(new Stone(src[i]));
            } else {
                result.add(new Stone());
            }
        }
        return result;
    }

    //  get / set

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public byte getMetalCount() { return metalCount; }
    public void setMetalCount(byte newMetalCount) {
        if (newMetalCount > 0 && newMetalCount != metalCount && newMetalCount < 20) {
            metalWeights = copyFloatArray(metalWeights, newMetalCount);
            metalCount = newMetalCount;
        }
    }

    public short getStoneCount() { return (short) (stones == null ? 0 : stones.size()); }
    public void setStoneCount(short newCount) {
        if (newCount >= 0 && newCount != getStoneCount() && newCount < 50) {
            stones = copyStones(stones, newCount);
        }
    }

    public float[] getMetalWeights() { return metalWeights; }
    public void setMetalWeights(float[] newWeights) {
        if (newWeights == null) return;
        this.metalCount = (byte) newWeights.length;
        this.metalWeights = copyFloatArray(newWeights, this.metalCount);
    }

    public void setMetalWeight(int index, float weight) throws DecorationsException {
        DecorationsException.checkIndex(index, metalCount, "металла");
        DecorationsException.checkRange(weight, 0.1, 1000, "Вес металла");
        this.metalWeights[index] = weight;
    }

    public ArrayList<Stone> getStones() { return stones; }
    public void setStones(ArrayList<Stone> newStones) {
        if (newStones == null) return;
        this.stones = copyStones(newStones, newStones.size());
    }

    public Stone getStone(int index) throws DecorationsException {
        DecorationsException.checkIndex(index, getStoneCount(), "камня");
        return stones.get(index);
    }

    public void setStone(int index, Stone stone) throws DecorationsException {
        DecorationsException.checkIndex(index, getStoneCount(), "камня");
        this.stones.set(index, new Stone(stone));
    }

    public int getUniqueNumber() { return uniqueNumber; }
    public void setUniqueNumber(int uniqueNumber) { this.uniqueNumber = uniqueNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    //  вывод на экран

    public void printInfo() {
        System.out.println("Вид украшения: " + type);
        System.out.println("Уникальный номер: " + uniqueNumber);
        System.out.println("Владелец: " + ownerName);

        System.out.println("Число металлов: " + metalCount);
        System.out.print("Вес металлов (г): ");
        for (int i = 0; i < metalCount; i++) {
            System.out.print(metalWeights[i] + " ");
        }
        System.out.println();

        System.out.println("Число камней: " + getStoneCount());
        for (int i = 0; i < stones.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + stones.get(i));
        }
    }

    //  свой ввод с клавиатуры (без Scanner)

    public static String inString() throws DecorationsException {
        String str;
        try {
            str = keyboard.readLine();
        } catch (IOException e) {
            throw new DecorationsException("не удалось прочитать строку с клавиатуры",
                    DecorationsException.INPUT_ERROR);
        }
        if (str == null) {
            throw new DecorationsException("ввод с клавиатуры закончился", DecorationsException.END_OF_INPUT);
        }
        return str.trim();
    }

    public static int inInt() throws DecorationsException {
        return Integer.parseInt(inString());
    }

    public static double inDouble() throws DecorationsException {
        return Double.parseDouble(inString().replace(',', '.'));
    }

    public static int readInt(String what, int min, int max) {
        boolean flag = false;
        int value = 0;
        do {
            flag = false;
            try {
                System.out.println(what + " (от " + min + " до " + max + "):");
                value = inInt();
                DecorationsException.checkRange(value, min, max, what);
            } catch (NumberFormatException e) {
                flag = true;
                DecorationsException.notInteger(what);
            } catch (DecorationsException e) {
                flag = true;
                e.showRepeat();
            } catch (Exception e) {
                flag = true;
                DecorationsException.unexpected(e);
            }
        } while (flag);
        return value;
    }

    public static double readDouble(String what, double min, double max) {
        boolean flag = false;
        double value = 0;
        do {
            flag = false;
            try {
                System.out.println(what + ":");
                value = inDouble();
                DecorationsException.checkRange(value, min, max, what);
            } catch (NumberFormatException e) {
                flag = true;
                DecorationsException.notNumber(what);
            } catch (DecorationsException e) {
                flag = true;
                e.showRepeat();
            } catch (Exception e) {
                flag = true;
                DecorationsException.unexpected(e);
            }
        } while (flag);
        return value;
    }

    public static String readText(String what, int maxLength, boolean allowDigits) {
        boolean flag = false;
        String value = "";
        do {
            flag = false;
            try {
                System.out.println(what + ":");
                value = inString();
                DecorationsException.checkText(value, what, maxLength, allowDigits);
            } catch (DecorationsException e) {
                flag = true;
                e.showRepeat();
            } catch (Exception e) {
                flag = true;
                DecorationsException.unexpected(e);
            }
        } while (flag);
        return value;
    }

    public void input() {
        type = readText("Вид украшения", 30, false);
        ownerName = readText("Имя владельца", 50, false);
        uniqueNumber = readInt("Уникальный номер", 1, 999999);

        metalCount = (byte) readInt("Количество металлов", 1, 19);
        metalWeights = new float[metalCount];
        for (int i = 0; i < metalCount; i++) {
            metalWeights[i] = (float) readDouble("Вес металла " + (i + 1) + " (г)", 0.1, 1000);
        }

        short stoneCount = (short) readInt("Количество камней", 0, 49);
        stones = new ArrayList<>();
        for (int i = 0; i < stoneCount; i++) {
            System.out.println("Камень " + (i + 1) + ":");
            Stone stone = new Stone();
            stone.input();
            stones.add(stone);
        }
    }

    public void fillRandom() {
        String[] types = {"Кольцо", "Браслет", "Колье", "Серьги", "Кулон"};
        Random rnd = new Random();

        type = types[rnd.nextInt(types.length)];
        ownerName = "Владелец" + rnd.nextInt(1000);
        uniqueNumber = rnd.nextInt(9000) + 1000;

        metalCount = (byte) (rnd.nextInt(3) + 1);
        metalWeights = new float[metalCount];
        for (int i = 0; i < metalCount; i++) {
            metalWeights[i] = (float) (Math.round((rnd.nextDouble() * 20 + 1) * 100) / 100.0);
        }

        short stoneCount = (short) (rnd.nextInt(4) + 1);
        stones = new ArrayList<>();
        for (int i = 0; i < stoneCount; i++) {
            stones.add(new Stone());
        }
    }

    public double sumOfStones() {
        double sum = 0;
        for (Stone stone : stones) {
            sum += stone.getCost();
        }
        return sum;
    }

    public double biggestStoneCarat() throws DecorationsException {
        DecorationsException.checkStones(getStoneCount(), type);
        double max = stones.get(0).getCarat();
        for (int i = 1; i < stones.size(); i++) {
            if (stones.get(i).getCarat() > max) {
                max = stones.get(i).getCarat();
            }
        }
        return max;
    }

    public float totalWeightOfMetals() {
        float total = 0;
        for (int i = 0; i < metalCount; i++) {
            total += metalWeights[i];
        }
        return total;
    }

    public void compareByStoneCost(Decorations other) {
        double myCost = this.sumOfStones();
        double otherCost = other.sumOfStones();

        System.out.println("Украшение \"" + this.type + "\": стоимость камней = " + myCost);
        System.out.println("Украшение \"" + other.type + "\": стоимость камней = " + otherCost);

        if (myCost > otherCost) {
            System.out.println("Первое украшение дороже по камням.");
        } else if (myCost < otherCost) {
            System.out.println("Второе украшение дороже по камням.");
        } else {
            System.out.println("Стоимость камней одинаковая.");
        }
    }

    public static void compareByMetalWeight(Decorations a, Decorations b) {
        float weightA = a.totalWeightOfMetals();
        float weightB = b.totalWeightOfMetals();
        float diff = weightA - weightB;

        System.out.println("Украшение \"" + a.type + "\": вес металлов = " + weightA + " г");
        System.out.println("Украшение \"" + b.type + "\": вес металлов = " + weightB + " г");

        if (diff > 0) {
            System.out.println("Первое украшение тяжелее на " + diff + " г.");
        } else if (diff < 0) {
            System.out.println("Первое украшение легче на " + (-diff) + " г.");
        } else {
            System.out.println("Вес металлов одинаковый.");
        }
    }

    public void saveToFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println(type);
            writer.println(uniqueNumber);
            writer.println(ownerName);

            writer.println(metalCount);
            for (int i = 0; i < metalCount; i++) {
                writer.println(metalWeights[i]);
            }

            writer.println(getStoneCount());
            for (Stone stone : stones) {
                writer.println(stone.getName());
                writer.println(stone.getCarat());
                writer.println(stone.getCost());
            }
        } catch (IOException e) {
            DecorationsException.fileWriteError(fileName);
        }
    }

    private void loadFromFile(String fileName) throws DecorationsException {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            try {
                String newType = DecorationsException.checkLine(reader.readLine(), fileName);
                int newNumber = Integer.parseInt(DecorationsException.checkLine(reader.readLine(), fileName));
                String newOwner = DecorationsException.checkLine(reader.readLine(), fileName);

                byte newMetalCount = Byte.parseByte(DecorationsException.checkLine(reader.readLine(), fileName));
                DecorationsException.checkRange(newMetalCount, 1, 19, "Число металлов в файле " + fileName);
                float[] newWeights = new float[newMetalCount];
                for (int i = 0; i < newMetalCount; i++) {
                    newWeights[i] = Float.parseFloat(DecorationsException.checkLine(reader.readLine(), fileName));
                    DecorationsException.checkRange(newWeights[i], 0.1, 1000, "Вес металла в файле " + fileName);
                }

                short newStoneCount = Short.parseShort(DecorationsException.checkLine(reader.readLine(), fileName));
                DecorationsException.checkRange(newStoneCount, 0, 49, "Число камней в файле " + fileName);
                ArrayList<Stone> newStones = new ArrayList<>();
                for (int i = 0; i < newStoneCount; i++) {
                    String name = DecorationsException.checkLine(reader.readLine(), fileName);
                    double carat = Double.parseDouble(DecorationsException.checkLine(reader.readLine(), fileName));
                    double cost = Double.parseDouble(DecorationsException.checkLine(reader.readLine(), fileName));
                    DecorationsException.checkRange(carat, 0.01, 1000, "Караты камня в файле " + fileName);
                    DecorationsException.checkRange(cost, 0, 100000000, "Стоимость камня в файле " + fileName);
                    newStones.add(new Stone(name, carat, cost));
                }

                type = newType;
                uniqueNumber = newNumber;
                ownerName = newOwner;
                metalCount = newMetalCount;
                metalWeights = newWeights;
                stones = newStones;
            } catch (NumberFormatException e) {
                throw new DecorationsException("в файле " + fileName + " вместо числа записано что-то другое",
                        DecorationsException.FILE_ERROR);
            } finally {
                reader.close();
            }
        } catch (FileNotFoundException e) {
            throw new DecorationsException("файл " + fileName + " не найден", DecorationsException.FILE_ERROR);
        } catch (IOException e) {
            throw new DecorationsException("не удалось прочитать файл " + fileName, DecorationsException.FILE_ERROR);
        }
    }
}
