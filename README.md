# TPPipeLine-AittimchirineMeryem

## Description
Projet Java/Maven (classe Calculatrice + tests JUnit) avec un pipeline Jenkins
en 4 étapes : Checkout, Build, Test, Package.



## Rapport

### Objectif
Mettre en place un pipeline d'intégration continue avec Jenkins qui récupère le
code depuis GitHub, le compile, exécute les tests unitaires et génère un fichier
.jar.

### Outils utilisés
- Jenkins (exécuté dans un conteneur Docker)
- GitHub (hébergement du code)
- Maven 3.9 (build et gestion des dépendances)
- JDK 17 ou supérieur
- JUnit 5 (tests unitaires)

### Explication du Jenkinsfile
- **Checkout** : Jenkins récupère le code depuis le dépôt GitHub.
- **Build** : `mvn clean compile` nettoie le projet et compile le code Java.
- **Test** : `mvn test` exécute les tests JUnit, et les résultats sont publiés
  dans Jenkins grâce à l'étape `junit`.
- **Package** : `mvn package -DskipTests` génère le fichier `.jar`, archivé par
  Jenkins avec `archiveArtifacts`.
- **post** : affiche un message selon que le pipeline réussit ou échoue.

### Résultat
Le pipeline s'exécute avec succès (`Finished: SUCCESS`) : les 2 tests unitaires
passent et le fichier `tp-pipeline-1.0.jar` est généré et archivé.

### Conclusion
Ce TP m'a permis de comprendre comment automatiser les étapes de compilation,
de test et de packaging d'un projet grâce à un pipeline Jenkins défini dans un
Jenkinsfile versionné avec le code source.