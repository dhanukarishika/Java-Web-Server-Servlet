package com.bridgelabz.web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

/** First assignment: plain Java web server, without Spring Boot or Tomcat. */
public class SimpleHttpServer {
    private static final int DEFAULT_PORT = 9000;

    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? DEFAULT_PORT : Integer.parseInt(args[0]);
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", SimpleHttpServer::handleRoot);
        server.createContext("/echoHeader", SimpleHttpServer::handleHeader);
        server.createContext("/echoGet", SimpleHttpServer::handleGet);
        server.createContext("/echoPost", SimpleHttpServer::handlePost);
        server.start();
        System.out.println("Java HTTP Server started at http://localhost:" + port);
    }

    private static void handleRoot(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestURI().getPath().equals("/")) {
            respond(exchange, 404, "Not found");
            return;
        }
        if (!requireMethod(exchange, "GET")) return;
        respond(exchange, 200, "Java web server is running! Try /echoHeader, /echoGet, /echoPost");
    }

    private static void handleHeader(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "GET")) return;
        respond(exchange, 200, "Headers: " + exchange.getRequestHeaders());
    }

    private static void handleGet(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "GET")) return;
        respond(exchange, 200, "Query parameters: " + parseForm(exchange.getRequestURI().getRawQuery()));
    }

    private static void handlePost(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "POST")) return;
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        respond(exchange, 200, "POST parameters: " + parseForm(body));
    }

    private static boolean requireMethod(HttpExchange exchange, String method) throws IOException {
        if (method.equalsIgnoreCase(exchange.getRequestMethod())) return true;
        exchange.getResponseHeaders().set("Allow", method);
        respond(exchange, 405, "Method not allowed. Use " + method);
        return false;
    }

    private static Map<String, String> parseForm(String raw) {
        Map<String, String> params = new LinkedHashMap<>();
        if (raw == null || raw.isEmpty()) return params;
        for (String part : raw.split("&")) {
            if (part.isEmpty()) continue;
            String[] pair = part.split("=", 2);
            params.put(decode(pair[0]), pair.length == 2 ? decode(pair[1]) : "");
        }
        return params;
    }

    private static String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }

    private static void respond(HttpExchange exchange, int status, String text) throws IOException {
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }
}
