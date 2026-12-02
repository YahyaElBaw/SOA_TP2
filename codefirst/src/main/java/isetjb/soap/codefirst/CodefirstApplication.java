package isetjb.soap.codefirst;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"isetjb.soap.codefirst", "isetjb.soap.start"})
public class CodefirstApplication {

    public static void main(String[] args) {
        SpringApplication.run(CodefirstApplication.class, args);
    }
}
