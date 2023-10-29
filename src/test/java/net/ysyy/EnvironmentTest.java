package net.ysyy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author Yin
 * @since 2023/10/25 8:56 星期三
 */
@SpringBootTest
public class EnvironmentTest {

    @Value("download.path")
    String downloadPath;

    @Test
    public void testEnvironment() {
        System.out.println(downloadPath);
    }
}
