import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        try {
            run();
        } catch (DecorationsException | RuntimeException e) {
            DecorationsException.report(e);   // "ленивые" ошибки ловим здесь
        }
    }

    private static ArrayList<Stone> stones(double... caratCostPairs) {
        ArrayList<Stone> list = new ArrayList<>();
        for (int i = 0; i + 1 < caratCostPairs.length; i += 2) {
            list.add(new Stone(caratCostPairs[i], caratCostPairs[i + 1]));
        }
        return list;
    }

    private static void run() throws DecorationsException {
        System.out.println(" Покупка украшений \n");

        Decorations d1 = new Decorations();
        System.out.println(" Украшение 1 (конструктор по умолчанию) ");
        d1.printInfo();
        System.out.println();

        Decorations d2 = new Decorations("Серьги", (byte) 2,
                new float[]{5.5f, 3.2f}, stones(0.5, 15000.0, 0.7, 18000.0), 2002, "Мария Ионеску");
        System.out.println(" Украшение 2 (с параметрами и владельцем) ");
        d2.printInfo();
        System.out.println();

        Decorations d3 = new Decorations("Браслет", (byte) 1,
                new float[]{20.0f}, stones(1.0, 50000.0), 3003);
        System.out.println(" Украшение 3 (без владельца) ");
        d3.printInfo();
        System.out.println();

        Decorations d4 = new Decorations(d2);
        d4.setUniqueNumber(4004);
        System.out.println(" Украшение 4 (копия украшения 2) ");
        d4.printInfo();
        System.out.println();

        Decorations d5 = new Decorations();
        d5.fillRandom();
        System.out.println(" Украшение 5 (случайные значения) ");
        d5.printInfo();
        System.out.println();

        Decorations d6 = new Decorations();
        System.out.println(" Украшение 6: введите данные с клавиатуры ");
        d6.input();
        System.out.println(" Украшение 6 (введено с клавиатуры) ");
        d6.printInfo();
        System.out.println();

        // сохранение в файлы
        d1.saveToFile("d1.txt");
        d2.saveToFile("d2.txt");
        d3.saveToFile("d3.txt");
        d4.saveToFile("d4.txt");
        d5.saveToFile("d5.txt");
        d6.saveToFile("d6.txt");

        Decorations d7 = new Decorations("d2.txt");
        System.out.println(" Украшение 7 (загружено из файла d2.txt) ");
        d7.printInfo();
        System.out.println();

        // демонстрация обработки ошибки: несуществующий файл
        // конструктор Decorations(String) сам ловит ошибку и сообщает о ней
        new Decorations("net_takogo_faila.txt");
        System.out.println();

        // клад: ArrayList вместо массива
        System.out.println(" Формируем клад \n");
        ArrayList<Decorations> treasure = new ArrayList<>();
        treasure.add(new Decorations());
        treasure.add(new Decorations(d3));
        treasure.add(new Decorations("Колье", (byte) 3,
                new float[]{12.0f, 8.0f, 4.0f},
                stones(2.0, 80000.0, 1.5, 60000.0), 5005, "Николай Ротару"));
        Decorations random = new Decorations();
        random.fillRandom();
        treasure.add(random);
        treasure.add(new Decorations("d1.txt"));

        System.out.println(" Содержимое клада ");
        for (int i = 0; i < treasure.size(); i++) {          // цикл for
            System.out.println("Сокровище " + (i + 1) + ":");
            treasure.get(i).printInfo();
            System.out.println();
        }

        System.out.println(" Кратко (forEach):");
        treasure.forEach(t -> System.out.println(" - " + t.getType() + ", камней: " + t.getStoneCount()));
        System.out.println();

        // самое "каменистое"
        Decorations current = treasure.get(0);
        for (Decorations item : treasure) {                  // for-each
            if (current.getStoneCount() <= item.getStoneCount()) {
                current = item;
            }
        }
        System.out.println(" Самое каменистое:");
        current.printInfo();
        System.out.println();

        System.out.println(" Сравнение по стоимости камней ");
        treasure.get(0).compareByStoneCost(treasure.get(1));
        System.out.println();
        treasure.get(2).compareByStoneCost(treasure.get(3));
        System.out.println();

        System.out.println(" Сравнение по весу металлов ");
        Decorations.compareByMetalWeight(treasure.get(0), treasure.get(1));
        System.out.println();
        Decorations.compareByMetalWeight(treasure.get(2), treasure.get(3));
        System.out.println();

        String bestType = treasure.get(0).getType();
        double bestCarat = treasure.get(0).biggestStoneCarat();
        for (int i = 1; i < treasure.size(); i++) {
            double carat = treasure.get(i).biggestStoneCarat();
            if (carat > bestCarat) {
                bestCarat = carat;
                bestType = treasure.get(i).getType();
            }
        }
        System.out.println("Украшение с самым крупным камнем: " + bestType + " (" + bestCarat + " карат)");

        System.out.println("Всего создано украшений: " + Decorations.totalCreated);
        System.out.println("УРРРААА ! ! !");
    }
}
