package net.ysyy.core;

import org.springframework.core.Ordered;

/**
 * @author Yin
 * @since 2023/10/18 9:43 星期三
 */
public interface CommandHandler extends Ordered {
    boolean support(String cmd);

    void handle(String cmd);
}
