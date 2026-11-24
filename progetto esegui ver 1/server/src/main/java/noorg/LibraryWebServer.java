package noorg;

import com.sun.net.httpserver.HttpServer;
import lombok.extern.slf4j.Slf4j;
import noorg.routehandlers.UserRouteHandler;
import noorg.service.UserService;

import java.io.IOException;
import java.net.InetSocketAddress;

@Slf4j
public class LibraryWebServer {

    private HttpServer server;

    private final int port = 8000;

    public static void main(String[] args) {
        LibraryWebServer libraryWebServer = new LibraryWebServer();
        libraryWebServer.init();
    }

    public void init() {
        log.info("Initializing server...");

        try {
            server = HttpServer.create( new InetSocketAddress(port), 0);
            log.info("Server started at port {}..", port);
            server.createContext("/users", new UserRouteHandler(new UserService()));
            server.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
