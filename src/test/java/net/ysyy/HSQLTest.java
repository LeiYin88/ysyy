package net.ysyy;

import org.hsqldb.Server;
import org.hsqldb.util.DatabaseManagerSwing;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class HSQLTest {
    @Test
    public void server() throws IOException {
        Server server = new Server();
        server.start();
        System.in.read();
    }

    public static void main(String[] args) {
        DatabaseManagerSwing.main(args);
    }
}
