package isetjb.soap.clientducf;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Vector;

import isetjb.soap.clientducf.model.Country;

public class ClientSoapSansFramework {

    public static void main(String[] args) {
        try {
            // Section 1: Définition de l'URL du endpoint SOAP et ouverture de la connexion
            String wsEndPoint = "http://localhost:8765/CountryWS";
            URL url = URI.create(wsEndPoint).toURL();
            URLConnection connection = url.openConnection();

            // Section 2: Configuration de la connexion HTTP (méthode POST, Content-Type XML SOAP)
            HttpURLConnection httpConn = (HttpURLConnection) connection;
            httpConn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
            httpConn.setRequestMethod("POST");
            httpConn.setDoOutput(true);

            // Section 3: Préparation du message SOAP (Enveloppe SOAP 1.1 et Corps avec opération listOfCountries)
            String xmlOutput = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" \n" +
                    "                   xmlns:star=\"http://soap.isetjb/start\">\n" +
                    "   <soapenv:Header/>\n" +
                    "   <soapenv:Body>\n" +
                    "      <star:listOfCountries>\n" +
                    "         <continent></continent>\n" +
                    "      </star:listOfCountries>\n" +
                    "   </soapenv:Body>\n" +
                    "</soapenv:Envelope>";

            byte[] buffer = xmlOutput.getBytes(Charset.forName("UTF-8"));

            // Section 4: Envoi de la requête SOAP via le flux de sortie (OutputStream)
            OutputStream out = httpConn.getOutputStream();
            out.write(buffer);
            out.close();

            // Section 5: Lecture de la réponse XML reçue depuis le serveur
            InputStreamReader isr = new InputStreamReader(httpConn.getInputStream(), Charset.forName("UTF-8"));
            BufferedReader in = new BufferedReader(isr);
            String responseString = "";
            StringBuilder outputString = new StringBuilder();
            while ((responseString = in.readLine()) != null) {
                outputString.append(responseString);
            }
            in.close();

            System.out.println("=== Réponse XML brute reçue du Web Service ===");
            System.out.println(outputString.toString());
            System.out.println();

            // Section 6: Découpage et décodage des pays reçus en objets Country
            System.out.println("=== Liste des Pays décodés (Objets Country) ===");
            Vector<String> listePays = getTokens(outputString.toString());
            for (int i = 0; i < listePays.size(); i++) {
                Country c = decoderPays(listePays.elementAt(i));
                System.out.println(c.toString());
            }

        } catch (Exception ex) {
            System.out.println("Erreur invocation SOAP: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static Vector<String> getTokens(String str) {
        Vector<String> tokens = new Vector<>();
        String leReste = str;

        while (leReste.indexOf("<return>") > -1) {
            String currentToken = leReste.substring(leReste.indexOf("<return>") + 8, leReste.indexOf("</return>"));
            tokens.add(currentToken);
            leReste = leReste.substring(leReste.indexOf("</return>") + 9);
        }
        return tokens;
    }

    public static Country decoderPays(String paysEnXML) {
        String code = extractTag(paysEnXML, "code");
        String nom = extractTag(paysEnXML, "nom");
        String capitale = extractTag(paysEnXML, "capitale");
        String continent = extractTag(paysEnXML, "continent");
        String popStr = extractTag(paysEnXML, "population");
        int population = 0;
        try {
            if (!popStr.isEmpty()) {
                population = Integer.parseInt(popStr);
            }
        } catch (NumberFormatException e) {
            population = 0;
        }

        return new Country(code, nom, population, capitale, continent);
    }

    private static String extractTag(String xml, String tag) {
        String open = "<" + tag + ">";
        String close = "</" + tag + ">";
        int start = xml.indexOf(open);
        int end = xml.indexOf(close);
        if (start != -1 && end != -1) {
            return xml.substring(start + open.length(), end).trim();
        }
        return "";
    }
}
