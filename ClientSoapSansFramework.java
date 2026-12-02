import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Vector;

public class ClientSoapSansFramework {

    public static void main(String[] args) {
        try {
            // Section 1 : Configuration de l'URL du service et ouverture de connexion
            String wsEndPoint = "http://localhost:8765/CountryWS";
            URL url = new URL(wsEndPoint);
            URLConnection connection = url.openConnection();

            // Section 2 : Configuration de la requête HTTP (méthode POST, entête SOAP text/xml)
            HttpURLConnection httpConn = (HttpURLConnection) connection;
            httpConn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
            httpConn.setRequestMethod("POST");			
            httpConn.setDoOutput(true);		

            // Section 3 : Construction de l'enveloppe SOAP XML pour la méthode listOfCountries
            String xmlOutput = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" \n"+
                               "				   xmlns:star=\"http://soap.isetjb/start\">\n"+
                               "   <soapenv:Header/>\n"+
                               "   <soapenv:Body>\n"+
                               "      <star:listOfCountries>\n"+
                               "         <continent></continent>\n"+
                               "      </star:listOfCountries>\n"+
                               "   </soapenv:Body>\n"+
                               "</soapenv:Envelope>";				

            byte[] buffer = xmlOutput.getBytes(Charset.forName("UTF-8"));

            // Section 4 : Envoi du message SOAP à travers le flux de sortie
            OutputStream out = httpConn.getOutputStream();
            out.write(buffer);
            out.close();

            // Section 5 : Réception et lecture du flux de réponse HTTP/SOAP
            InputStreamReader isr = new InputStreamReader(httpConn.getInputStream(), Charset.forName("UTF-8"));
            BufferedReader in = new BufferedReader(isr);
            String responseString = "";
            StringBuilder outputString = new StringBuilder();
            while ((responseString = in.readLine()) != null) {
                outputString.append(responseString);
            }			
            in.close();

            // Affichage du message SOAP brut
            System.out.println("=== Réponse XML SOAP ===");
            System.out.println(outputString.toString());  
            System.out.println("\n=== Affichage formaté des pays décodés ===");

            // Section 6 : Extraction des tokens <return> et décodage de chaque pays
            Vector<String> listePays = getTokens(outputString.toString());
            for (int i=0; i<listePays.size(); i++) {		
                decoderPays(listePays.elementAt(i));
            }	

        } catch(Exception ex) {
            System.out.println("Exception: " + ex.toString());
            ex.printStackTrace();
        }        
    }
    
    public static Vector<String> getTokens(String str) {
        Vector<String> tokens = new Vector<>();
        String leReste = str;
    
        while (leReste.indexOf("<return>") > -1) {
            String currentToken = leReste.substring(leReste.indexOf("<return>")+8, leReste.indexOf("</return>"));
            tokens.add(currentToken);
            leReste = leReste.substring(leReste.indexOf("</return>")+9);
        }
        return tokens;
    }
	
    public static void decoderPays(String paysEnXML) {
        String code = extractTag(paysEnXML, "code");
        String nom = extractTag(paysEnXML, "nom");
        String capitale = extractTag(paysEnXML, "capitale");
        String continent = extractTag(paysEnXML, "continent");
        String population = extractTag(paysEnXML, "population");

        // Format demandé : SP - Spain - Madrid - Europe : 46704000
        System.out.println(code + " - " + nom + " - " + capitale + " - " + continent + " : " + population);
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
