package net.ysyy;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import net.ysyy.component.Command;
import net.ysyy.component.Console;
import net.ysyy.component.Menu;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

import javax.annotation.Resource;
import java.io.File;
import java.nio.charset.Charset;
import java.util.List;

import static net.ysyy.Constants.COMMENT_PREFIX;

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
        SpringApplication.run(VideoFactoryApplication.class, args);
    }

    @Override
    public void run(ApplicationArguments args) {
        List<String> paths = args.getOptionValues("bat");
        if (paths != null) {
            File file;
            for (String path : paths) {
                if ((file = new File(path)).exists()) {
                    List<String> rows = FileUtil.readLines(file, Charset.defaultCharset());
                    for (String row : rows) {
                        if (StrUtil.isNotBlank(row)) {
                            row = row.trim(); // 左右去空
                            if (!row.startsWith(COMMENT_PREFIX)) {
                                int i = row.indexOf(COMMENT_PREFIX);
                                if (i == -1) { // 该行不存在注释，直接执行
                                    command.exec(row);
                                } else {
                                    // 处理注释
                                    row = row.substring(0, i);
                                    if (StrUtil.isNotBlank(row)) {
                                        command.exec(row);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    System.out.printf("The file [%s] does not exist. Please confirm and execute again", file.getAbsolutePath());
                    return; // 有一个文件不存在，就退出
                }
            }
            return; // 执行完毕程序退出
        }

        System.out.println("Welcome！Please enter your action: ");
        menu.main();

        //noinspection InfiniteLoopStatement
        while (true) {
            command.exec(console.readLine());
        }
    }
}
