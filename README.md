# TP Service SOAP - Spring Boot + Apache CXF

## Lancer
    mvn spring-boot:run

## URLs
- WSDL       : http://localhost:8082/services/ws?wsdl
- Console H2 : http://localhost:8082/h2-console  (jdbc:h2:mem:testdb / sa / vide)

## Test avec SoapUI
File > New SOAP Project > Initial WSDL = URL du WSDL ci-dessus.
Opérations : getComptes, getCompteById, createCompte, deleteCompte.

<img width="1270" height="674" alt="1" src="im/Capture d'écran 2026-12-09 025640.png" />

<img width="1270" height="674" alt="1" src="im/Capture d'écran 2026-12-09 025828.png" />

<img width="1270" height="674" alt="1" src="im/Capture d'écran 2026-12-09 025938.png" />

<img width="1270" height="674" alt="1" src="im/Capture d'écran 2026-12-09 025908.png" />

<img width="1270" height="674" alt="1" src="im/Capture d'écran 2026-12-09 030010.png" />

