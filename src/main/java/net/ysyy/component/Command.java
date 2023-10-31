package net.ysyy.component;

import net.ysyy.core.CommandHandler;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author Yin
 * @since 2023/10/18 9:39 星期三
 */
@Component
public class Command {

    @Resource
    List<CommandHandler> commandHandlers;

    /**
     * 执行命令
     *
     * @param cmd 键入的命令
     */
    public void exec(String cmd) {
        for (CommandHandler commandHandler : commandHandlers) {
            if (commandHandler.support(cmd)) {
                commandHandler.handle(cmd);
                return;
            }
        }
    }
}
