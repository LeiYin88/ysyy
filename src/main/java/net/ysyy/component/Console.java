package net.ysyy.component;

import org.springframework.stereotype.Component;

import java.util.Scanner;

/**
 * 接收控制台命令
 *
 * @author Yin
 * @since 2023/10/18 9:27 星期三
 */
@Component
public class Console {

    private final Scanner scanner = new Scanner(System.in);

    public String readLine() {
        System.out.print("ysyy>");
        return scanner.nextLine();
    }
}
