package day02;

public class Casting {
    public static void main(String[] args) {
        System.out.println(7 / 2);
        System.out.println(7 / 2.0);
        System.out.println((int) 9.99);
        System.out.println((double) 7 / 2);

        int max = Integer.MAX_VALUE;
        System.out.println(max + 1);
        System.out.println((byte) 200);

        char c = 'A';
        System.out.println(c + 1);
        System.out.println((char) (c + 1));
    }
}