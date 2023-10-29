package net.ysyy.core.handler;

import net.ysyy.core.CommandHandler;
import org.springframework.stereotype.Component;

/**
 * @author Yin
 * @since 2023/10/18 9:55 星期三
 */
@Component
public class ExitCommandHandler implements CommandHandler {
    @Override
    public boolean support(String cmd) {
        if (cmd != null) {
            cmd = cmd.trim();
            return cmd.equalsIgnoreCase("exit") || cmd.equalsIgnoreCase("quit");
        }
        return false;
    }

    @Override
    public void handle(String cmd) {
        System.exit(0);
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
