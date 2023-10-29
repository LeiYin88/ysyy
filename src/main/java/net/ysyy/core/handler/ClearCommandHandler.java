package net.ysyy.core.handler;

import net.ysyy.core.CommandHandler;
import net.ysyy.core.CommandLine;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author Yin
 * @since 2023/10/18 9:50 星期三
 */
@Component
public class ClearCommandHandler implements CommandHandler {

    @Resource
    CommandLine commandLine;

    @Override
    public boolean support(String cmd) {
        return cmd != null && cmd.trim().equalsIgnoreCase("clear");
    }

    @Override
    public void handle(String cmd) {
        try {
            commandLine.clearConsole();
        } catch (Exception ex) {
            // TODO 记录日志
            // swallow
        }
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
