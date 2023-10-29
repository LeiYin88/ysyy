package net.ysyy.config;

import com.beust.jcommander.JCommander;
import com.beust.jcommander.UnixStyleUsageFormatter;
import net.ysyy.core.command.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

/**
 * @author Yin
 * @since 2023/10/22 23:03 星期日
 */
@Configuration
public class CommandArgsConfiguration {

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public JCommander addCommand(@Qualifier("addCommandArgs") Command command) {
        JCommander jCommander = new JCommander(command);
        jCommander.setProgramName(command.name());
        jCommander.setUsageFormatter(new UnixStyleUsageFormatter(jCommander));
        return jCommander;
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public JCommander deleteCommand(@Qualifier("deleteCommandArgs") Command command) {
        JCommander jCommander = new JCommander(command);
        jCommander.setProgramName(command.name());
        jCommander.setUsageFormatter(new UnixStyleUsageFormatter(jCommander));
        return jCommander;
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public JCommander searchCommand(@Qualifier("searchCommandArgs") Command command) {
        JCommander jCommander = new JCommander(command);
        jCommander.setProgramName(command.name());
        jCommander.setUsageFormatter(new UnixStyleUsageFormatter(jCommander));
        return jCommander;
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public JCommander playCommand(@Qualifier("playCommandArgs") Command command) {
        JCommander jCommander = new JCommander(command);
        jCommander.setProgramName(command.name());
        jCommander.setUsageFormatter(new UnixStyleUsageFormatter(jCommander));
        return jCommander;
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public AddCommandArgs addCommandArgs() {
        return new AddCommandArgs();
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public DeleteCommandArgs deleteCommandArgs() {
        return new DeleteCommandArgs();
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public SearchCommandArgs searchCommandArgs() {
        return new SearchCommandArgs();
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public PlayCommandArgs playCommandArgs() {
        return new PlayCommandArgs();
    }
}
