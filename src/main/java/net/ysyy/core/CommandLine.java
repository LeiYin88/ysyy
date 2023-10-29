package net.ysyy.core;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 用于执行一些控制台的命令
 *
 * @author Yin
 * @since 2023/10/10 11:34 星期二
 */
@Component
@SuppressWarnings("UnusedReturnValue")
public class CommandLine {

    private final ProcessBuilder processBuilder = new ProcessBuilder().inheritIO();

    /**
     * 清空操作系统的控制台输出
     *
     * @return 链式编程
     * @throws Exception 可能抛出的异常
     */
    public CommandLine clearConsole() throws Exception {
        processBuilder
                .command("cmd", "/c", "cls")
                .start()
                .waitFor();
        return this;
    }

    /**
     * 按任意键继续
     *
     * @return 链式编程
     * @throws Exception 可能抛出的异常
     */
    public CommandLine pause() throws Exception {
        processBuilder
                .command("cmd", "/c", "pause")
                .start()
                .waitFor();
        return this;
    }

    /**
     * 执行脚本
     *
     * @return 链式编程
     * @throws Exception 可能抛出的异常
     */
    public CommandLine exec(String cmd) throws Exception {
        processBuilder
                .command("cmd", "/c", cmd)
                .start()
                .waitFor();
        return this;
    }

    /**
     * 执行命令
     *
     * @return 链式编程
     * @throws Exception 可能抛出的异常
     */
    public CommandLine exec(String exe, String... args) throws Exception {
        List<String> command = new ArrayList<>();
        command.add("cmd");
        command.add("/c");
        command.add(exe);
        command.addAll(Arrays.asList(args));

        processBuilder
                .command(command)
                .start()
                .waitFor();
        return this;
    }
}
