# Singleton - INF461

Le depot suit l'organisation du depot de reference : `Singleton.java` et `Client.java` separes.
L'exemple du cours fournit un acces paresseux a une instance unique, ainsi que les operations
de calcul du support. La variante synchronise `getInstance()` et verifie les appels concurrents.

## Executer les deux versions

Depuis ce dossier, dans PowerShell :

```powershell
$sources = Get-ChildItem course-example\src -Recurse -Filter *.java
javac -d course-example\out $sources.FullName
java -cp course-example\out singleton.Client

$sources = Get-ChildItem modified-example\src -Recurse -Filter *.java
javac -d modified-example\out $sources.FullName
java -cp modified-example\out singleton.Client
```

Le dossier `diagrams` contiendra les modeles UML des deux versions.
