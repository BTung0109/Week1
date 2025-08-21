package Data;

import java.util.function.Function;
import java.util.function.Predicate;

public class Rule {
    public final String name;
    public final Predicate<Context> when;
    public final Function<Context, Recommendation> then;

    public Rule(String name, Predicate<Context> when, Function<Context, Recommendation> then) {
        this.name = name;
        this.when = when;
        this.then = then;
    }
}
