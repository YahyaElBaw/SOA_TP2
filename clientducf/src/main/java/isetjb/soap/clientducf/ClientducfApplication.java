package isetjb.soap.clientducf;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClientducfApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ClientducfApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("== Lancement de ClientSoapSansFramework ==");
        ClientSoapSansFramework.main(args);
    }
}
