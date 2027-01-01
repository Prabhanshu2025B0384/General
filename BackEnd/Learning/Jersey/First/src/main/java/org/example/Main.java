package org.example;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;

import java.net.URI;

public class Main {

    public static void main(String[] args) {

        URI uri = URI.create("http://localhost:8080/");

        ResourceConfig config = new ResourceConfig();
        config.register(MyResource.class);

        config.register(ShooterResource.class);
        config.register(ShootersRepository.class);

        var server = GrizzlyHttpServerFactory.createHttpServer(
                uri,
                config
        );

        System.out.println("Server started at http://localhost:8080");

        System.out.println("Press Enter to stop...");
        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }

        server.shutdownNow();
    }
}