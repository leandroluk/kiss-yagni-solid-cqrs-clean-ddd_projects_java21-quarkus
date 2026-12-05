package com.company.app;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;

/**
 * Root Quarkus entry point for the modular monolith application.
 *
 * @spec REQ-CORE-009
 */
@QuarkusMain
public final class Application {
    public static void main(String[] args) {
        Quarkus.run(args);
    }
}
