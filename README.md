# Kata Tondeuse

## Prérequis
- Java 17+
- Maven 3.9+

## Lancer les tests
```bash
mvn test
```

## Construire et exécuter
```bash
mvn -q -DskipTests package
java -jar target/kata-tondeuse-1.0.0.jar input.txt
```

### Format d'entrée
```
5 5
1 2 N
GAGAGAGAA
3 3 E
AADAADADDA
```

### Sortie attendue
```
1 3 N
5 1 E
```
