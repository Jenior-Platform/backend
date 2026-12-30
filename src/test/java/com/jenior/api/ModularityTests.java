package com.jenior.api;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModule;
import org.springframework.modulith.core.ApplicationModules;

import static org.assertj.core.api.Assertions.assertThat;

public class ModularityTests {
    private final ApplicationModules modules = ApplicationModules.of(JeniorApiApplication.class);
    @Test
    public void shouldDetectIdentityModule() {
        assertThat(modules.getModuleByName("identity"))
                .isPresent();
    }
    @Test
    void shouldExposeIdentityApi() {

        ApplicationModule identity = modules.getModuleByName("identity")
                .orElseThrow();

        assertThat(identity.getNamedInterfaces().getByName("api"))
                .isPresent();
    }
    @Test
    void shouldRespectModuleBoundaries() {

        modules.verify();
    }
}
