# CompanyManager - DSA

En aquesta pràctica he implementat la interfície `CompanyManager` que teníem a Atenea per gestionar empreses i els seus treballadors.

## Com ho he fet

Per guardar les empreses he fet servir un `HashMap<String, Company>` amb el nom de l'empresa com a clau. Així quan afegeixo un treballador busco directament l'empresa amb el `get` i l'afegeixo a la seva llista (`ArrayList`).

Si torno a afegir una empresa amb el mateix nom, em quedo amb la que ja tenia perquè si fes un altre `put` perdria tots els treballadors. Si intento afegir un treballador a una empresa que no existeix, llanço `MyException`. Si només en consulto els treballadors, retorno una llista buida.

## Com els he ordenat

Els dos mètodes d'ordenar fan pràcticament el mateix. Per això he fet un mètode a part que recorre les empreses i ajunta tots els treballadors en una llista amb `addAll`. Després faig el `sort` amb un `Comparator` segons si els vull per nom o per sou, de menor a major.

Per exemple, al `Main` he afegit el Marc i la Júlia a Vueling i l'Anna a Aena. Si els ordeno per nom em surt l'Anna, la Júlia i el Marc. Si després consulto només els de Vueling em continuen sortint el Marc i la Júlia en l'ordre en què els havia afegit.

## Com ho he provat

He fet les proves amb Maven i el JDK 17. A IntelliJ es pot obrir directament el `pom.xml`. Per veure l'exemple es pot executar el `Main` i per passar els tests de JUnit es pot executar `CompanyManagerImplTest` o fer:

```bash
mvn test
```
