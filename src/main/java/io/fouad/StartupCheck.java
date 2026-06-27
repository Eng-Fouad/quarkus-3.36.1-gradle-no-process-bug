package io.fouad;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

/**
 * Forces eager resolution of {@link GreetingConfig} at startup so that a missing
 * greeting.message surfaces as SRCFG00014.
 */
@ApplicationScoped
public class StartupCheck {

    @Inject
    GreetingConfig config;

    void onStart(@Observes StartupEvent ev) {
        System.out.println("STARTUP_CHECK greeting.message=" + config.message());
    }
}
