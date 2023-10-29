package net.ysyy.component;

import com.beust.jcommander.JCommander;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 菜单组件
 *
 * @author Yin
 * @since 2023/10/18 9:09 星期三
 */
@Component
public class Menu {

    @Resource
    JCommander addCommand;

    @Resource
    JCommander deleteCommand;

    @Resource
    JCommander searchCommand;

    @Resource
    JCommander playCommand;

    @SuppressWarnings("ConfusingMainMethod")
    public void main() {
        System.out.println("search\t\t\t\t\t(Search for the video you want to watch)");
        System.out.println("add\t\t\t\t\t\t(Add your favorite videos)");
        System.out.println("delete\t\t\t\t\t(Delete videos you don't like)");
        System.out.println("play\t\t\t\t\t(Play Video)");
        System.out.println("clear\t\t\t\t\t(Clear console contents)");
        System.out.println("help <command> | --all\t(View command options or view all commands)");
    }

    /**
     * search 命令可用参数
     */
    public void searchDetail() {
        searchCommand.usage();
    }

    /**
     * add 命令可用参数
     */
    public void addDetail() {
        addCommand.usage();
    }

    /**
     * delete 命令可用参数
     */
    public void deleteDetail() {
        deleteCommand.usage();
    }

    /**
     * play 命令可用参数
     */
    public void playDetail() {
        playCommand.usage();
    }
}
