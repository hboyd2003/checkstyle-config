package dev.hboyd.checkstyle.fixture;

import java.util.List;
import java.util.Objects;

/**
 * A small example class written in the expected dev.hboyd.checkstyle style.
 *
 * <p>Used by the {@code checkstyleFixtures} Gradle task to verify that the configuration loads and that conforming
 * code passes.</p>
 *
 * @since 1.0.0
 */
public final class Greeter {
    private final String greeting;

    /**
     * Creates a greeter.
     *
     * @param greeting the greeting prefix
     * @since 1.0.0
     */
    public Greeter(final String greeting) {
        this.greeting = Objects.requireNonNull(greeting, "greeting");
    }

    /**
     * Greets everyone in {@code names}.
     *
     * @param names the names to greet
     * @return one greeting per name
     * @since 1.0.0
     */
    public List<String> greetAll(final List<String> names) {
        return names.stream()
            .map(name -> this.greeting + ", " + name + "!")
            .toList();
    }
}
