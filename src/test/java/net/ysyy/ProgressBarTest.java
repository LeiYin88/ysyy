package net.ysyy;

/**
 * @author Yin
 * @since 2023/10/23 15:17 星期一
 */
public class ProgressBarTest {
    static int prev = 0;

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i <= 100; i++) {
            System.out.print(ab(i + "%"));
            Thread.sleep(1000);
        }
    }

    public static String ab(String str) {
        int len = prev, i = 0;
        prev = str.length();
        while (i++ < len) {
            //noinspection StringConcatenationInLoop
            str = "\b" + str;
        }
        return str;
    }
}
