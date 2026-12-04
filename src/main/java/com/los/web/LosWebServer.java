package com.los.web;

import com.los.config.AppConfig;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

/**
 * Embedded HTTP REST & Web Application Server using JDK built-in HttpServer.
 */
// [Hinglish] Ye class JDK ke built-in HttpServer aur Java 21 Virtual Threads ka use karke Mini LOS ka embedded REST API aur Web Dashboard server start/stop karti hai.
public class LosWebServer {

    private final int port;
    private HttpServer server;

    // [Hinglish] Ye default constructor AppConfig se configured server port load karke LosWebServer initialize karta hai.
    public LosWebServer() {
        this.port = AppConfig.getInstance().getServerPort();
    }

    // [Hinglish] Ye parameterized constructor custom port number accept karke LosWebServer instance banata hai.
    public LosWebServer(int port) {
        this.port = port;
    }

    // [Hinglish] Ye synchronized method configured port (ya fallback ports 8085, 8081, 8888, 9090) par HttpServer bind karta hai, LosHttpHandler register karta hai aur virtual-thread executor ke saath server start karta hai.
    public synchronized void start() throws IOException {
        if (server != null) {
            return;
        }
        int actualPort = this.port;
        IOException lastEx = null;
        for (int p : new int[]{actualPort, 8085, 8081, 8888, 9090}) {
            try {
                server = HttpServer.create(new InetSocketAddress(p), 0);
                actualPort = p;
                lastEx = null;
                break;
            } catch (IOException e) {
                lastEx = e;
            }
        }
        if (server == null && lastEx != null) {
            throw lastEx;
        }

        LosHttpHandler handler = new LosHttpHandler();
        server.createContext("/", handler);
        server.setExecutor(Executors.newVirtualThreadPerTaskExecutor()); // Java 21 Virtual Threads!
        server.start();
        System.out.println("================================================================================");
        System.out.printf("  Mini LOS Web Dashboard & REST Server running on http://localhost:%d%n", actualPort);
        System.out.println("================================================================================");
    }

    // [Hinglish] Ye synchronized method agar server chal raha ho toh use 1 second ke grace delay ke saath stop karta hai.
    public synchronized void stop() {
        if (server != null) {
            server.stop(1);
            server = null;
            System.out.println("[LosWebServer] Web server stopped.");
        }
    }

    // [Hinglish] Ye main entry point standalone mode mein LosWebServer ko instantiate karke start karta hai.
    public static void main(String[] args) throws IOException {
        LosWebServer webServer = new LosWebServer();
        webServer.start();
    }
}
