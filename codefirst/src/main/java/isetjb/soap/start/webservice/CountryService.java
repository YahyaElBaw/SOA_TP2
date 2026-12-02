package isetjb.soap.start.webservice;

import java.util.List;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import isetjb.soap.start.model.Country;

@WebService(targetNamespace = "http://soap.isetjb/start")
public interface CountryService {

    @WebMethod(operationName = "greetingsTo")
    String saluer(@WebParam(name = "nom") String nom);

    @WebMethod(operationName = "basicInfosCountry")
    Country basicInfosCountry(@WebParam(name = "nom") String nomPays);

    @WebMethod(operationName = "listOfCountries")
    List<Country> listOfCountries(@WebParam(name = "continent") String continent);
}
