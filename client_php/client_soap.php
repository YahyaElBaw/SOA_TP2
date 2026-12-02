<?php
/**
 * TP2 - Atelier SOA : Client PHP consommateur du service SOAP Java (CountryWS)
 * Endpoint WSDL : http://localhost:8765/CountryWS?wsdl
 */

$wsdl = "http://localhost:8765/CountryWS?wsdl";

$isCli = (php_sapi_name() === 'cli');
$br = $isCli ? "\n" : "<br/>\n";

if (!$isCli) {
    echo "<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Client PHP SOAP - CountryWS</title>";
    echo "<style>body{font-family:Arial,sans-serif;margin:30px;line-height:1.6;background:#f8f9fa;}";
    echo ".card{background:white;padding:20px;border-radius:8px;box-shadow:0 2px 5px rgba(0,0,0,0.1);margin-bottom:20px;}";
    echo "h1,h2{color:#2c3e50;} pre{background:#272822;color:#f8f8f2;padding:12px;border-radius:5px;overflow:auto;}";
    echo ".tag{display:inline-block;padding:2px 8px;border-radius:4px;font-size:0.85em;color:white;}";
    echo ".tag-success{background:#2ecc71;} .tag-info{background:#3498db;}";
    echo "</style></head><body>";
    echo "<div class='card'><h1>TP2 SOA : Client PHP SOAP (Consommation de CountryWS)</h1>";
    echo "<p>WSDL : <code>" . htmlspecialchars($wsdl) . "</code></p></div>";
}

try {
    // 1. Initialisation de SoapClient
    $clientCountryWS = new SoapClient($wsdl, [
        'trace' => 1,
        'exceptions' => true,
        'cache_wsdl' => WSDL_CACHE_NONE
    ]);

    // Test 1: greetingsTo
    if (!$isCli) echo "<div class='card'><h2>1. Appel de l'opération 'greetingsTo'</h2>";
    echo ($isCli ? "=== 1. Appel greetingsTo('Tunisia') ===\n" : "");
    try {
        $resultGreetings = $clientCountryWS->__soapCall("greetingsTo", [["nom" => "Tunisia"]]);
        echo "greetingsTo : ";
        if ($isCli) {
            print_r($resultGreetings);
            echo "\n";
        } else {
            echo "<strong>" . htmlspecialchars(is_object($resultGreetings) ? $resultGreetings->return : $resultGreetings) . "</strong>";
        }
    } catch (SoapFault $e) {
        echo "Erreur operation : " . $e->getMessage();
    } finally {
        echo $br;
    }
    if (!$isCli) echo "</div>";

    // Test 2: basicInfosCountry
    if (!$isCli) echo "<div class='card'><h2>2. Appel de l'opération 'basicInfosCountry' (nom='Spain')</h2>";
    echo ($isCli ? "=== 2. Appel basicInfosCountry('Spain') ===\n" : "");
    try {
        $resultInfo = $clientCountryWS->__soapCall("basicInfosCountry", [["nom" => "Spain"]]);
        echo "basicInfosCountry : ";
        if ($isCli) {
            print_r($resultInfo);
            echo "\n";
        } else {
            echo "<pre>";
            print_r($resultInfo);
            echo "</pre>";
        }
    } catch (SoapFault $e) {
        echo "Erreur operation : " . $e->getMessage();
    } finally {
        echo $br;
    }
    if (!$isCli) echo "</div>";

    // Test 3: listOfCountries
    if (!$isCli) echo "<div class='card'><h2>3. Appel de l'opération 'listOfCountries' (continent='')</h2>";
    echo ($isCli ? "=== 3. Appel listOfCountries('') ===\n" : "");
    try {
        $resultList = $clientCountryWS->__soapCall("listOfCountries", [["continent" => ""]]);
        echo "listOfCountries : ";
        if ($isCli) {
            print_r($resultList);
            echo "\n";
        } else {
            echo "<pre>";
            print_r($resultList);
            echo "</pre>";
        }
    } catch (SoapFault $e) {
        echo "Erreur operation : " . $e->getMessage();
    }
    if (!$isCli) echo "</div>";

} catch (SoapFault $e) {
    echo "Erreur Serveur : " . $e->getMessage() . $br;
}

if (!$isCli) {
    echo "</body></html>";
}
