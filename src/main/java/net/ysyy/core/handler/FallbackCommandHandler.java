package net.ysyy.core.handler;

import net.ysyy.core.CommandHandler;
import org.springframework.stereotype.Component;

/**
 * 处理无效命令
 *
 * @author Yin
 * @since 2023/10/18 10:00 星期三
 */
@Component
public class FallbackCommandHandler implements CommandHandler {
    @Override
    public boolean support(String cmd) {
        return true;
    }

    @Override
    public void handle(String cmd) {
        System.out.println("unknown command " + cmd);
    }

    @Override
    public int getOrder() {
        return Integer.MAX_VALUE;
    }
}
