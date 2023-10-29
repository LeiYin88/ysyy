package net.ysyy.core.handler;

import net.ysyy.component.Menu;
import net.ysyy.core.CommandHandler;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Yin
 * @since 2023/10/18 10:41 星期三
 */
@Component
public class HelpCommandHandler implements CommandHandler, InitializingBean {

    @Resource
    Menu menu;

    final Map<String, Runnable> actions = new HashMap<>(4);

    @Override
    public boolean support(String cmd) {
        if (cmd != null) {
            String[] split = cmd.split("\\s+");
            return split.length == 2 && split[0].equalsIgnoreCase("help");
        }
        return false;
    }

    @Override
    public void handle(String cmd) {
        String[] split = cmd.split("\\s+");
        String command = split[1].toLowerCase();
        Runnable runnable = actions.get(command);
        if (runnable == null) {
            System.out.println("There is no help document for this command: " + command);
            return;
        }
        runnable.run();
    }

    @Override
    public int getOrder() {
        return 0;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        actions.put("search", menu::searchDetail);
        actions.put("delete", menu::deleteDetail);
        actions.put("play", menu::playDetail);
        actions.put("add", menu::addDetail);
        actions.put("--all", menu::main);
    }
}
