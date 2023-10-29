package net.ysyy;

/**
 * @author Yin
 * @since 2023/10/22 22:21 星期日
 */
public class TestReadPassword {
    public static void main(String[] args) {
        System.out.print("password: ");
        char[] chars = System.console().readPassword();
        System.out.println(String.valueOf(chars));
    }
}
