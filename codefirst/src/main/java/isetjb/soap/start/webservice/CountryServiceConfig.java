package isetjb.soap.start.webservice;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import jakarta.xml.ws.Endpoint;

@Configuration
public class CountryServiceConfig {

    @Bean
    public Endpoint endpoint() {
        String sURL = "http://localhost:8765/CountryWS";
        System.out.println("--> SOAP Endpoint publishing on: " + sURL);
        Endpoint endpoint = Endpoint.publish(sURL, new CountryServiceImpl());
        System.out.println("--> SOAP Endpoint published successfully! WSDL available at: " + sURL + "?wsdl");
        return endpoint;
    }
}
