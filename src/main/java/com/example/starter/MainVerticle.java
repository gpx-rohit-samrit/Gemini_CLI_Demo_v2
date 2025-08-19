package com.example.starter;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.ext.web.Router;

public class MainVerticle extends AbstractVerticle {

  @Override
  public void start(Promise<Void> startPromise) {
    Router router = Router.router(vertx);

    // Root route
    router.get("/").handler(ctx ->
      ctx.response()
        .putHeader("content-type", "text/plain")
        .end("Welcome to Vert.x starter app!")
    );

    // Hello route (using separate handler)
    router.get("/hello").handler(HelloHandler.create());

    vertx.createHttpServer()
      .requestHandler(router)
      .listen(8888)
      .onSuccess(server -> {
        System.out.println("HTTP server started on port " + server.actualPort());
        startPromise.complete();
      })
      .onFailure(startPromise::fail);
  }
}
