package net.ysyy;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * @author Yin
 * @since 2023/10/25 9:05 星期三
 */
public class PathTest {

    @Test
    public void test() throws FileNotFoundException {
        String path = "vgallery";
        File file = new File(path);
        System.out.println(file.getAbsolutePath());

        FileInputStream fis = new FileInputStream("config.properties");
    }
}
