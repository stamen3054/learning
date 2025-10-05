package fix.session;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.ext.web.Route;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import quickfix.Session;

@Slf4j
@Component
public class FixVerticle extends AbstractVerticle {

    public FixVerticle(Vertx vertx) {
        this.vertx = vertx;
    }

    @Override
    public void start(Promise<Void> startPromise) throws Exception {
        Router router = Router.router(vertx);
        router.route("/test").handler(rc -> rc.response().end("abc"));
        router.route("/sendFixMessage").handler(this::sendFixMessage);
        vertx.createHttpServer().listen(8080).onSuccess(e -> log.info("server started on {}", e.actualPort())).onFailure(e -> log.error("server start fail", e.getCause()));
    }

    private void sendFixMessage(RoutingContext rc) {
        rc.response().end();
    }
}
