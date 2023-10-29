package net.ysyy;

import org.junit.jupiter.api.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Yin
 * @since 2023/10/23 11:30 星期一
 */
public class PatternTest {

    Pattern pattern = Pattern.compile("METHOD=(.*),URI=\"(.*)\",IV=(.*)");

    Pattern pattern2 = Pattern.compile("EXT-X-VERSION:([0-9]+)");

    @Test
    public void test() {
        Matcher matcher = pattern.matcher("METHOD=AES-128,URI=\"enc.key\"");
        boolean b = matcher.find();
        if (b) {
            int count = matcher.groupCount();
            System.out.println(count);
            for (int i = 0; i < count; i++) {
                System.out.println(matcher.group(i + 1));
            }
        }
    }

    @Test
    public void test2() {
        Matcher matcher = pattern2.matcher("#EXT-X-VERSION:3");
        boolean b = matcher.find();
        if (b) {
            int count = matcher.groupCount();
            for (int i = 0; i < count; i++) {
                System.out.println(matcher.group(i + 1));
            }
        }
    }
}
