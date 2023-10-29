package net.ysyy.core.handler;

import net.ysyy.core.CommandHandler;
import org.springframework.stereotype.Component;

/**
 * @author Yin
 * @since 2023/10/18 11:01 星期三
 */
@Component
public class SearchCommandHandler implements CommandHandler {
    @Override
    public boolean support(String cmd) {
        return false;
    }

    @Override
    public void handle(String cmd) {

    }

    @Override
    public int getOrder() {
        return 0;
    }
}
