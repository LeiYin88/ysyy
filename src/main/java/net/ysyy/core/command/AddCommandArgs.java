package net.ysyy.core.command;

import com.beust.jcommander.Parameter;
import lombok.Data;

import java.util.UUID;

/**
 * @author Yin
 * @since 2023/10/22 22:42 星期日
 */
@Data
public class AddCommandArgs implements Command {

    @Parameter
    private String videoName = UUID.randomUUID().toString();

    @Parameter(names = {"--index", "-i"}, description = "Index File URL")
    private String indexUrl;

    @Parameter(names = {"--url", "-u"}, description = "Video URL")
    private String url;

    @Parameter(names = {"--path", "-p"}, description = "Video File Path Pattern")
    private String path;

    @Override
    public String name() {
        return "add";
    }
}
