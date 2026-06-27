package io.fouad;

import io.smallrye.config.ConfigMapping;

@ConfigMapping(prefix = "greeting")
public interface GreetingConfig {
    String message(); // required, no default -> SRCFG00014 if the profile file isn't loaded
}
