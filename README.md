# TP2 SOA — Création et Consommation d'un Service Web SOAP

Atelier SOA (L3 MDW — ISET) dédié à la création d'un service Web SOAP selon l'approche **Code First** avec **JAX-WS** (`jakarta.xml.ws`) et à sa consommation depuis Java (sans framework) et PHP.

## Architecture du projet

- **`codefirst/`** (`isetjb.soap:codefirst`, port `8765`) : Service Web SOAP `CountryWS` (`CountryService`, `CountryServiceImpl`, `CountryRepository`) publié via `jakarta.xml.ws.Endpoint`.
- **`clientducf/`** (`isetjb.soap:clientducf`) : Client Java sans framework (`ClientSoapSansFramework.java`) envoyant une requête XML SOAP via `HttpURLConnection` et décodant manuellement les balises `<return>` en objets `Country`.
- **`client_php/`** (`client_soap.php`) : Client PHP utilisant la classe native `SoapClient` (nécessite l'activation de `extension=soap` dans `php.ini`).

## Opérations SOAP exposées

- **Endpoint :** `http://localhost:8765/CountryWS`
- **WSDL :** `http://localhost:8765/CountryWS?wsdl`
- **Namespace :** `http://soap.isetjb/start`

| Opération | Paramètre | Description |
| :--- | :--- | :--- |
| `greetingsTo` | `nom` | Retourne un message de salutation |
| `basicInfosCountry` | `nom` | Retourne les informations d'un pays (`Country`) |
| `listOfCountries` | `continent` | Liste les pays d'un continent (ou tous si vide) |

## Prérequis & Exécution

- Java 17, Maven 3.9+
- PHP 8+ avec `extension=soap` activée dans `php.ini`

### 1. Démarrer le serveur SOAP (`codefirst`)
```bash
cd codefirst
mvn spring-boot:run
```
Vérifier le WSDL dans le navigateur : `http://localhost:8765/CountryWS?wsdl`

### 2. Exécuter le client Java sans framework (`clientducf`)
```bash
cd clientducf
mvn spring-boot:run
```

### 3. Exécuter le client PHP SOAP
```bash
php client_php/client_soap.php
```
