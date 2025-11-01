package example;

import io.micronaut.context.ApplicationContext;
import io.micronaut.context.annotation.Factory;
import io.micronaut.context.annotation.Replaces;
import io.micronaut.context.annotation.Requires;
import io.micronaut.context.event.StartupEvent;
import io.micronaut.runtime.ApplicationConfiguration;
import io.micronaut.runtime.Micronaut;
import io.micronaut.runtime.event.annotation.EventListener;
import io.micronaut.runtime.server.EmbeddedServer;
import jakarta.inject.Singleton;

import java.net.URI;
import java.net.URL;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

@Singleton
@Requires(property = "web-enabled", value = "false", defaultValue = "false")
public class Application {

    @EventListener
    public void onStartup(StartupEvent event) {
        System.out.println("Application has started!");
    }

    public static void main(String[] args) {
        var batchMode = args.length > 0;
        System.setProperty("web-enabled", "true");
        Map<String, Object> properties = Collections.singletonMap("aweb-enabled", "false");
        Micronaut.build(args).properties(properties).start();
    }

    @Requires(property = "web-enabled", value = "false")
    @Factory
    static public class DisabledServerFactory {

        /**
         * Replaces the default NettyEmbeddedServer with a dummy implementation.
         * The method returns null, which effectively tells Micronaut to not start any server.
         */
        @Singleton
        @Replaces(EmbeddedServer.class)
        public EmbeddedServer disabledServer() {
            // Returning null for a Singleton bean is possible if using @Replaces and
            // effectively prevents the server from starting.
            return new EmbeddedServer(){
                @Override
                public ApplicationContext getApplicationContext() {
                    return null;
                }

                @Override
                public ApplicationConfiguration getApplicationConfiguration() {
                    return null;
                }

                @Override
                public boolean isRunning() {
                    return false;
                }

                @Override
                public int getPort() {
                    return -1;
                }

                @Override
                public String getHost() {
                    return null;
                }

                @Override
                public String getScheme() {
                    return null;
                }

                @Override
                public URL getURL() {
                    return null;
                }

                @Override
                public URI getURI() {
                    return null;
                }
            };
        }
    }

}
