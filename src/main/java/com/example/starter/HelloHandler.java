package com.example.starter;

import io.vertx.core.Handler;
import io.vertx.ext.web.RoutingContext;

public class HelloHandler {

  public static Handler<RoutingContext> create() {
    return ctx -> {
      ctx.response()
        .putHeader("content-type", "application/json")
        .end("{\"message\":\"Hello from Vert.x!\"}");
    };
  }
}
