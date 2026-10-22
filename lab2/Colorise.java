// Colorise.java
public class Colorise {
    public void Yellow() {
        System.out.print("\u001B[33m");   // жёлтый; print, а не println, чтобы не было лишнего переноса строки
    }

    public void Reset() {
        System.out.print("\u001B[0m");    // сброс цвета
    }
}
