package day02;

public class Primitives {
    public static void main(String[] args) {
        System.out.println("byte:   " + Byte.MIN_VALUE + " .. " + Byte.MAX_VALUE);
        System.out.println("short:  " + Short.MIN_VALUE + " .. " + Short.MAX_VALUE);
        System.out.println("int:    " + Integer.MIN_VALUE + " .. " + Integer.MAX_VALUE);
        System.out.println("long:   " + Long.MIN_VALUE + " .. " + Long.MAX_VALUE);

        char c = 'A';
        System.out.println((int) c);
        System.out.println((char) (c + 2));

        Integer x = 1000, y = 1000;
        System.out.println(x == y);
        System.out.println(x.equals(y));

        System.out.println(Integer.parseInt("123") + 1);
    }
}