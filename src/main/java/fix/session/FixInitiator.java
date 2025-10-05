package fix.session;

import org.springframework.stereotype.Component;
import quickfix.*;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

//@Component
public class FixInitiator {

    Initiator initiator;

    public FixInitiator(Application application, SessionSettings settings) throws ConfigError {
        this.initiator = ThreadedSocketInitiator
                .newBuilder()
                .withApplication(application)
                .withMessageFactory(new DefaultMessageFactory())
                .withMessageStoreFactory(new MemoryStoreFactory())
                .withSettings(settings)
                .build();
    }

    @PostConstruct
    public void init() throws ConfigError {
        initiator.start();
    }

    @PreDestroy
    public void destroy() {
        initiator.stop();
    }
}
