
package com.devops;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;

public class App {
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(8080), 0
        );

        server.createContext("/", exchange -> {
            String response = """
                Welcome to DevOps Training!
                Application: DevOps Demo
                Status: Running Successfully!
                Build Tool: Maven
                """;

            byte[] bytes = response.getBytes();
            exchange.sendResponseHeaders(200, bytes.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });

        server.start();
        System.out.println("Server started on port 8080");
    }
}
