package it.sevenbits.sevenquizzes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main class of the App
 */
@SpringBootApplication
public class Application {
    /**
     * Main entry point of the App
     * @param args console args
     */
    public static void main(final String[] args) {
        SpringApplication.run(Application.class, args);
    }
}