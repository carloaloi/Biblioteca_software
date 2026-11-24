package noorg.routehandlers;

import com.sun.net.httpserver.HttpHandler;

public abstract class AbstractRoutHandler implements HttpHandler {

    @Override
    public void handle(com.sun.net.httpserver.HttpExchange exchange) {
        switch (exchange.getRequestMethod()) {
            case "GET":
                handleGet(exchange);
                break;
            case "POST":
                handlePost(exchange);
                break;
            case "PUT":
                handlePut(exchange);
                break;
            case "DELETE":
                handleDelete(exchange);
                break;
            default:
                throw new IllegalArgumentException("Unsupported method: " + exchange.getRequestMethod());
        }
    }

    protected void sendResponse(com.sun.net.httpserver.HttpExchange exchange, int statusCode, String response) {
        try {
            exchange.sendResponseHeaders(statusCode, response.length());
            exchange.getResponseBody().write(response.getBytes());
            exchange.getResponseBody().close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected abstract void handleGet(com.sun.net.httpserver.HttpExchange exchange);

    protected abstract void handlePost(com.sun.net.httpserver.HttpExchange exchange);

    protected abstract void handlePut(com.sun.net.httpserver.HttpExchange exchange);

    protected abstract void handleDelete(com.sun.net.httpserver.HttpExchange exchange);
}
