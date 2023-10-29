package net.ysyy.core.handler;

import cn.hutool.core.util.ArrayUtil;
import com.beust.jcommander.JCommander;
import com.beust.jcommander.ParameterException;
import net.ysyy.core.CommandHandler;
import net.ysyy.core.command.AddCommandArgs;
import net.ysyy.core.downloader.FilePathDownloader;
import net.ysyy.core.downloader.IndexDownloader;
import net.ysyy.core.downloader.URLDownloader;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 根据索引文件下载
 *
 * @author Yin
 * @since 2023/10/18 11:05 星期三
 */
@Component
public class AddCommandHandler implements CommandHandler {

    @Resource
    FilePathDownloader filePathDownloader;

    @Resource
    IndexDownloader indexDownloader;

    @Resource
    URLDownloader urlDownloader;

    @Lookup(value = "addCommand")
    public JCommander allocate() {
        return null;
    }

    @Override
    public boolean support(String cmd) {
        if (cmd != null) {
            String[] split = cmd.split("\\s+");
            return split[0].equalsIgnoreCase("add");
        }
        return false;
    }

    @Override
    public void handle(String cmd) {
        String[] split = cmd.split("\\s+");
        if (split.length < 3) {
            System.out.println("Wrong command, requires correct options and parameters");
            return;
        }

        JCommander addCommand = allocate();

        try {
            addCommand.parse(ArrayUtil.remove(split, 0));
        } catch (ParameterException ex) {
            System.out.printf("Wrong command, cause: %s\n", ex.getMessage());
            return;
        }

        AddCommandArgs addCommandArgs = (AddCommandArgs) addCommand.getObjects().get(0);
        if (addCommandArgs.getUrl() != null) {
            // 根据URL直接下载完整视频文件
        }

        if (addCommandArgs.getIndexUrl() != null) {
            // 根据索引文件下载视频
            indexDownloader.download(addCommandArgs);
        }

        if (addCommandArgs.getPath() != null) {
            // 根据路径移动视频文件
        }
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
