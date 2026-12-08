# Patron Composite — INF461 (Devoir n° 1 de structuration)

**Étudiant :** GUIFFO TATCHIM JORESSE — **Matricule :** 25G2037
**Formation :** Master 1 Professionnel SIGL — Université de Yaoundé I
**Enseignante :** Pr KIMBI XAVERIA

Ce dépôt contient le code source de l'exemple vu en cours, de l'exemple modifié et de l'exercice pour le patron **Composite**.

## Contenu

| Package | Rôle |
|---|---|
| `src/cours/` | Exemple du cours : `Texte` (composant), `Paragraphe` (feuille), `Section` (composite) |
| `src/modifie/` | Variante : ajout de la feuille `Illustration` et de l'opération `afficher` (arborescence indentée) |
| `src/exercice/` | Exercice du cours : système de fichiers (`ElementSysteme`, `FichierTxt`, `FichierPdf`, `Dossier`) |
| `src/App.java` | Programme principal illustrant les trois cas |
| `src/tests/` | `ValidationCompositeTest` : contrôles par assertions |
| `docs/` | Diagrammes de classes (PNG et SVG) |

## Compiler et exécuter

Depuis la racine du projet, avec un JDK :

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out App
java -ea -cp out tests.ValidationCompositeTest
```
