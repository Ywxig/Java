// Свой класс ошибок для класса Decorations (и для Stone).
// Вся обработка ошибок описана здесь:
//  - методы check... проверяют значение и, если что-то не так,
//    выбрасывают DecorationsException;
//  - остальные методы выводят сообщение об ошибке,
//    их вызывают из блоков catch, чтобы в самом catch не было ничего лишнего.

public class DecorationsException extends Exception {

    // виды ошибок
    public static final int WRONG_VALUE = 1;   // значение вне допустимых границ
    public static final int EMPTY_TEXT = 2;    // пустая строка
    public static final int WRONG_INDEX = 3;   // индекс за пределами массива
    public static final int NO_STONES = 4;     // в украшении нет камней
    public static final int FILE_ERROR = 5;    // ошибка при работе с файлом
    public static final int INPUT_ERROR = 6;   // не получилось прочитать с клавиатуры
    public static final int END_OF_INPUT = 7;  // ввод закончился (Ctrl+D / Ctrl+Z)

    private final int code;

    public DecorationsException(String message, int code) {
        super(message);
        this.code = code;
    }

    public int getCode() { return code; }

    //  вывод сообщений

    public static void report(Exception e) {
        if (e instanceof DecorationsException) {
            ((DecorationsException) e).show();
        } else {
            unexpected(e);
        }
    }

    // просто показать ошибку
    public void show() {
        System.out.println("Ошибка: " + getMessage());
        // если ввод с клавиатуры закрыт, повторять ввод бессмысленно - будет вечный цикл
        if (code == END_OF_INPUT) {
            System.out.println("Вводить больше нечего, программа завершается.");
            System.exit(1);
        }
    }

    // показать ошибку и попросить ввести заново (для do - while)
    public void showRepeat() {
        show();
        System.out.println("Повторите ввод.");
    }

    // ввели не целое число (буквы, дробь, слишком большое число)
    public static void notInteger(String what) {
        System.out.println("Ошибка: «" + what + "» - нужно ввести целое число цифрами (например, 3).");
        System.out.println("Повторите ввод.");
    }

    // ввели не число
    public static void notNumber(String what) {
        System.out.println("Ошибка: «" + what + "» - нужно ввести число (например, 2.5 или 2,5).");
        System.out.println("Повторите ввод.");
    }

    // не получилось записать файл
    public static void fileWriteError(String fileName) {
        System.out.println("Ошибка: не удалось записать файл " + fileName);
    }

    // не получилось загрузить украшение из файла
    public static void fileNotLoaded(DecorationsException e) {
        System.out.println("Ошибка: " + e.getMessage());
        System.out.println("Украшение создано со значениями по умолчанию.");
    }

    // ошибка, которую никто не ожидал (на всякий случай)
    public static void unexpected(Exception e) {
        System.out.println("Непредвиденная ошибка: " + e);
        System.out.println("Повторите ввод.");
    }

    //  проверки (выбрасывают ошибку)

    // целое число в границах
    public static void checkRange(int value, int min, int max, String what) throws DecorationsException {
        if (value < min || value > max) {
            throw new DecorationsException("значение «" + what + "» должно быть от " + min
                    + " до " + max + ", а введено " + value, WRONG_VALUE);
        }
    }

    // дробное число в границах
    public static void checkRange(double value, double min, double max, String what) throws DecorationsException {
        // Double.parseDouble спокойно читает "NaN" и "Infinity", их надо отсечь отдельно
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new DecorationsException("значение «" + what + "» должно быть обычным числом, а не NaN или Infinity",
                    WRONG_VALUE);
        }
        if (value < min || value > max) {
            throw new DecorationsException("значение «" + what + "» должно быть от " + num(min)
                    + " до " + num(max) + ", а введено " + num(value), WRONG_VALUE);
        }
    }

    // текст: не пустой, не слишком длинный, хотя бы одна буква, при необходимости без цифр
    public static void checkText(String text, String what, int maxLength, boolean allowDigits)
            throws DecorationsException {
        if (text == null || text.trim().isEmpty()) {
            throw new DecorationsException("поле «" + what + "» не может быть пустым", EMPTY_TEXT);
        }
        if (text.length() > maxLength) {
            throw new DecorationsException("поле «" + what + "» слишком длинное (больше "
                    + maxLength + " символов)", WRONG_VALUE);
        }
        boolean hasLetter = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                hasLetter = true;
            }
            if (!allowDigits && Character.isDigit(c)) {
                throw new DecorationsException("в поле «" + what + "» не должно быть цифр", WRONG_VALUE);
            }
        }
        if (!hasLetter) {
            throw new DecorationsException("в поле «" + what + "» должна быть хотя бы одна буква", WRONG_VALUE);
        }
    }

    // индекс внутри массива
    public static void checkIndex(int index, int size, String what) throws DecorationsException {
        if (size == 0) {
            throw new DecorationsException("массив " + what + " пустой, обращаться по индексу нельзя", WRONG_INDEX);
        }
        if (index < 0 || index >= size) {
            throw new DecorationsException("индекс " + what + " " + index + " выходит за массив (можно от 0 до "
                    + (size - 1) + ")", WRONG_INDEX);
        }
    }

    // есть ли в украшении камни
    public static void checkStones(int stoneCount, String type) throws DecorationsException {
        if (stoneCount <= 0) {
            throw new DecorationsException("в украшении \"" + type + "\" нет камней", NO_STONES);
        }
    }

    // строка из файла: если null, значит файл закончился раньше времени
    public static String checkLine(String line, String fileName) throws DecorationsException {
        if (line == null) {
            throw new DecorationsException("файл " + fileName + " закончился раньше, чем нужно (не хватает данных)",
                    FILE_ERROR);
        }
        return line.trim();
    }

    // чтобы 1000.0 печаталось как 1000
    private static String num(double x) {
        if (x == Math.rint(x) && Math.abs(x) < 1e15) {
            return String.valueOf((long) x);
        }
        return String.valueOf(x);
    }
}
