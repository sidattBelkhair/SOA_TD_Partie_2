# SOA_TD_Partie_2
SOA_TD
# SOA_TD_Partie_2

## Architecture & But

Ce projet est une mini-architecture orientée services :
- 1 service **SOAP** ("soap-service") : reçoit des requêtes XML type entreprise legacy
- 1 service **middle-service** : expose des API REST (JSON), communique en SOAP avec le service précédent et traduit toutes les données entre XML et JSON, ce qui permet à des clients modernes de consommer des APIs.
- 1 **consumer-service** : joue le client REST qui consomme le middle via HTTP/JSON.

Arborescence typique :
```
TD_PARTIE_2/
├── soap-service/
├── middle-service/
└── consumer-service/
```

---

## 1) SOAP-SERVICE : Simulation "Legacy" Entreprise

**Expose des opérations SOAP sur les serveurs :**
- `CreateServer` (ajouter un serveur)
- `ListServers` (obtenir tous les serveurs)
- `StartServer` / `StopServer`
- etc.

**Exemple d’appel XML / SOAP** :

### Requête : Créer un serveur (`CreateServerRequest`)

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:tns="http://example.com/soap">
    <soapenv:Header/>
    <soapenv:Body>
        <tns:CreateServerRequest>
            <name>web-01</name>
            <ipAddress>192.168.0.101</ipAddress>
        </tns:CreateServerRequest>
    </soapenv:Body>
</soapenv:Envelope>
```

### Réponse XML :
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:tns="http://example.com/soap">
    <soapenv:Header/>
    <soapenv:Body>
        <tns:CreateServerResponse>
            <server>
                <id>1</id>
                <name>web-01</name>
                <ipAddress>192.168.0.101</ipAddress>
                <status>false</status>
            </server>
        </tns:CreateServerResponse>
    </soapenv:Body>
</soapenv:Envelope>
```

**Comment lancer le service SOAP** :
```
cd soap-service/demo/
./mvnw spring-boot:run
```
*L’endpoint SOAP est accessible à `http://localhost:8081/ws` (ou le port choisi)*

---

## 2) MIDDLE-SERVICE : La passerelle SOAP ⇄ REST

**Expose des API REST** pour que les clients puissent travailler en JSON moderne tout en pilotant le système legacy.

### Transformation : SOAP XML <=> REST JSON

#### Ex — POST `/api/servers` : créer un serveur

##### (1) Tu fais appel en JSON REST :

```http
POST http://localhost:8082/api/servers
Content-Type: application/json

{
  "name": "web-01",
  "ipAddress": "192.168.0.101"
}
```

##### (2) Middle-service traduit cela en XML SOAP (et interroge le soap-service) :

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:tns="http://example.com/soap">
    <soapenv:Header/>
    <soapenv:Body>
        <tns:CreateServerRequest>
            <name>web-01</name>
            <ipAddress>192.168.0.101</ipAddress>
        </tns:CreateServerRequest>
    </soapenv:Body>
</soapenv:Envelope>
```

##### (3) soap-service répond en XML SOAP (cf. plus haut) ; middle-service **convertit** en JSON pour le client REST :

```json
{
  "id": 1,
  "name": "web-01",
  "ipAddress": "192.168.0.101",
  "status": false
}
```

### Quelques endpoints REST et leurs exemples

- **Liste de tous les serveurs :**
    ```
    GET http://localhost:8082/api/servers
    ```
    **Réponse JSON :**
    ```json
    [
      {
        "id": 1,
        "name": "web-01",
        "ipAddress": "192.168.0.101",
        "status": false
      },
      {
        "id": 2,
        "name": "db-01",
        "ipAddress": "192.168.0.102",
        "status": true
      }
    ]
    ```

- **Démarrer un serveur**
    ```
    POST http://localhost:8082/api/servers/1/start
    ```
    **Réponse JSON**
    ```json
    {
      "id": 1,
      "name": "web-01",
      "ipAddress": "192.168.0.101",
      "status": true
    }
    ```

**Comment lancer le middle-service** :
```
cd middle-service/demo/
./mvnw spring-boot:run
```
*Par défaut sur `http://localhost:8082/`. Swagger disponible sur `/swagger-ui.html`.*

---

## 3) CONSUMER-SERVICE : Client moderne REST

- **Appelle le middle-service en REST/JSON**
- Peut afficher les serveurs ou proposer une petite interface/restclient

### Exemple d’appel REST depuis le consumer-service

```http
GET http://localhost:8083/consumer/servers
```
**Réponse reçue** (simplement proxifiée depuis le middle-service) :

```json
[
  {
    "id": 1,
    "name": "web-01",
    "ipAddress": "192.168.0.101",
    "status": true
  },
  {
    "id": 2,
    "name": "db-01",
    "ipAddress": "192.168.0.102",
    "status": true
  }
]
```

**Comment lancer le consumer-service** :
```
cd consumer-service/demo/
./mvnw spring-boot:run
```
*API sur `http://localhost:8083/consumer/`*

---

## Comment tout exécuter (étape par étape)

1. **Lancer PostgreSQL** (si besoin; voir README de chaque service ou utiliser Docker)
2. **Lancer le soap-service**
    ```
    cd soap-service/demo/
    ./mvnw spring-boot:run
    ```
3. **Lancer le middle-service**
    ```
    cd middle-service/demo/
    ./mvnw spring-boot:run
    ```
4. **Lancer le consumer-service**
    ```
    cd consumer-service/demo/
    ./mvnw spring-boot:run
    ```

5. **Tester via Postman, Swagger (http://localhost:8082/swagger-ui.html), ou navigateur/cURL**

---

## Structure des fichiers d’exemple

```
TD_PARTIE_2/
├─ soap-service/
│  └─ demo/
│     └─ src/main/java/com/example/demo/...
├─ middle-service/
│  └─ demo/
│     └─ src/main/java/com/example/demo/...
├─ consumer-service/
│  └─ demo/
│     └─ src/main/java/com/example/demo/...
```

---

## Git : travail & push sur la bonne branche

1. Initialiser le repo (si besoin) et l’origin :
    ```bash
    git init
    git add .
    git commit -m "init: projet SOA_TD_Partie_2"
    git branch -M main
    git remote add origin https://github.com/sidattBelkhair/SOA_TD_Partie_2.git
    git push -u origin main
    ```
2. **Créer et basculer sur la branche demandée (SOAP_TO_REST)** :
    ```bash
    git checkout -b SOAP_TO_REST
    git add .
    git commit -m "Partie B terminée : stub SOAP, middle REST et consommateur"
    git push -u origin SOAP_TO_REST
    ```
3. **A chaque update :**  
    ```bash
    git add .
    git commit -m "fix/exemple: update …"
    git push
    ```

---

## Aide rapide

- Pour tester le SOAP : [SoapUI Community Edition](https://www.soapui.org/)
- Pour REST/JSON : [Postman](https://www.postman.com/) ou Curl/HTTPie
- Les ports peuvent être changés dans chaque `application.properties`.
- Swagger te permet d’explorer tous les endpoints REST du middle-service en une seule page.

---

**Auteurs :**  
- Belkhair Sidatt  
- [github.com/sidattBelkhair/SOA_TD_Partie_2](https://github.com/sidattBelkhair/SOA_TD_Partie_2)

Bon développement ! 🚀
