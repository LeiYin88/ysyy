package net.ysyy.core.command;

import com.beust.jcommander.Parameter;
import lombok.Data;

/**
 * @author Yin
 * @since 2023/10/22 23:38 星期日
 */
@Data
public class SearchCommandArgs implements Command {
    @Parameter(names = {"--all", "-a"}, description = "Print All Video")
    private Boolean all;

    @Parameter(names = {"--vague", "-u"}, description = "Print Matched videos")
    private String vague;

    @Override
    public String name() {
        return "search";
    }
}
