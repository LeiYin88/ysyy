package net.ysyy;

import net.ysyy.component.Command;
import net.ysyy.component.Console;
import net.ysyy.component.Menu;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

import javax.annotation.Resource;

/**
 * 收录视频，快捷播放
 *
 * @author Yin
 * @since 2023/10/18 9:04 星期三
 */
@PropertySource("file:${user.dir}/config.properties")
@SpringBootApplication
public class VideoFactoryApplication implements ApplicationRunner {

    @Resource
    Menu menu;

    @Resource
    Console console;

    @Resource
    Command command;

    public static void main(String[] args) {
        SpringApplication.run(VideoFactoryApplication.class);
    }

    @Override
    @SuppressWarnings("ALL")
    public void run(ApplicationArguments args) {
        System.out.println("Welcome！Please enter your action: ");
        menu.main();

        while (true) {
            command.exec(console.readLine());
        }
    }
}
