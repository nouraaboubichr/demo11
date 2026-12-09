# TP Service SOAP - Spring Boot + Apache CXF

## Lancer
    mvn spring-boot:run

## URLs
- WSDL       : http://localhost:8082/services/ws?wsdl
- Console H2 : http://localhost:8082/h2-console  (jdbc:h2:mem:testdb / sa / vide)

## Test avec SoapUI
File > New SOAP Project > Initial WSDL = URL du WSDL ci-dessus.
Opérations : getComptes, getCompteById, createCompte, deleteCompte.

<img width="1270" height="674" alt="1" src="images/Capture d'écran 2026-09-10 040018.png" />

<img width="1270" height="674" alt="1" src="images/Capture d'écran 2026-09-10 040044.png" />

<img width="1270" height="674" alt="1" src="images/Capture d'écran 2026-09-10 040058.png" />

<img width="1270" height="674" alt="1" src="images/Capture d'écran 2026-09-10 050915.png" />

<img width="1270" height="674" alt="1" src="images/Capture d'écran 2026-09-10 040018.png" />

<img width="1270" height="674" alt="1" src="images/Capture d'écran 2026-09-10 040044.png" />

<img width="1270" height="674" alt="1" src="images/Capture d'écran 2026-09-10 040058.png" />

<img width="1270" height="674" alt="1" src="images/Capture d'écran 2026-09-10 050915.png" />
