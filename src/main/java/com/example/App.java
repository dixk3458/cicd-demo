package com.example;

import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {

    public static void main(String[] args) throws Exception {

        int port = Integer.parseInt(
            System.getenv().getOrDefault("PORT", "8080")
        );

        HttpServer server =
            HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> {

            byte[] response =
                "Hello from Jenkins CI/CD!\n"
                    .getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set(
                "Content-Type",
                "text/plain; charset=UTF-8"
            );

            exchange.sendResponseHeaders(200, response.length);

            try (var output = exchange.getResponseBody()) {
                output.write(response);
            }
        });

        server.start();

        System.out.println(
            "cicd-demo is listening on port " + port
        );
    }
}
