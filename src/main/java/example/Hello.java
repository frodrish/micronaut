package example;

import io.micronaut.context.annotation.Requires;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

@Controller("/")
@Requires(property = "web-enabled", value = "true", defaultValue = "false")
public class Hello {

    @Get("/")
    public String index() {
        return "Hello, world!";
    }

    @Get("/{name}")
    public String greet(String name) {
        return "Hello, " + name + "!";
    }
}
