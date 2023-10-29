package net.ysyy;

import com.beust.jcommander.JCommander;
import com.beust.jcommander.Parameter;
import com.beust.jcommander.UnixStyleUsageFormatter;
import net.ysyy.core.command.AddCommandArgs;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Yin
 * @since 2023/10/22 21:41 星期日
 */
public class JCommanderTestCase {

    @SuppressWarnings("ALL")
    static class Args {
        @Parameter
        private List<String> parameters = new ArrayList<>();

        @Parameter(names = {"-log", "-verbose"}, description = "Level of verbosity")
        private Integer verbose = 1;

        @Parameter(names = "-groups", description = "Comma-separated list of group names to be run")
        private String groups;

        @Parameter(names = "-debug", description = "Debug mode")
        private boolean debug = false;

        private Integer setterParameter;

        @Parameter(names = "-setterParameter", description = "A parameter annotation on a setter method")
        public void setParameter(Integer value) {
            this.setterParameter = value;
        }

        @Override
        public String toString() {
            return "Args{" +
                    "parameters=" + parameters +
                    ", verbose=" + verbose +
                    ", groups='" + groups + '\'' +
                    ", debug=" + debug +
                    ", setterParameter=" + setterParameter +
                    '}';
        }
    }

    @Test
    public void test01() {
        Args args = new Args();
        String[] argv = {"-log", "2", "-groups", "unit"};
        JCommander jCommander = JCommander.newBuilder()
                .addObject(args)
                .build();

        jCommander.parse(argv);
        jCommander.usage();

        System.out.println(args);
        System.out.println(args.parameters);
    }

    static class UserInfoArgs {
        @Parameter(names = {"-u", "-username"}, description = "Your username")
        private String username;

        @Parameter(names = {"-p", "-password"}, description = "Your password", password = true, echoInput = false)
        private String password;

        @Override
        public String toString() {
            return "UserInfoArgs{" +
                    "username='" + username + '\'' +
                    ", password='" + password + '\'' +
                    '}';
        }
    }

    @Test
    public void test2() {
        String[] args = new String[]{"-u", "root", "-p"};
        UserInfoArgs userInfoArgs = new UserInfoArgs();
        JCommander jCommander = JCommander.newBuilder()
                .addObject(userInfoArgs)
                .build();

//        jCommander.setConsole(new JDK6Console(System.console()));
        jCommander.parse(args);
        jCommander.usage();

        System.out.println(userInfoArgs);
    }

    @Test
    public void test3() {
        String[] args = new String[]{"-u"};
        UserInfoArgs userInfoArgs = new UserInfoArgs();
        JCommander jCommander = JCommander.newBuilder()
                .addObject(userInfoArgs)
                .build();

//        jCommander.setConsole(new JDK6Console(System.console()));
        jCommander.parse(args);
        jCommander.usage();

        System.out.println(userInfoArgs);
    }

    @Test
    public void test4() throws IOException {
        AddCommandArgs addCommand = new AddCommandArgs();
        JCommander jCommander = new JCommander(addCommand);
        jCommander.setProgramName("add");
        jCommander.setUsageFormatter(new UnixStyleUsageFormatter(jCommander) );
        jCommander.setAllowParameterOverwriting(true);
        jCommander.usage();

        jCommander.parse("add", "-i", "asdf", "-u", "sdf");
        System.out.println(addCommand);

        jCommander.parse("add", "-i", "ssdf");
        System.out.println(addCommand);
    }
}
