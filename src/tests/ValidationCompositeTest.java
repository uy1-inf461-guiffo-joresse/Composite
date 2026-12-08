package tests;

public class ValidationCompositeTest {
    public static void main(String[] args) {
        verifierCours();
        verifierModifie();
        verifierExercice();
        System.out.println("Tous les tests du patron Composite ont réussi.");
    }

    private static void verifierCours() {
        cours.Section chap = new cours.Section("Chapitre 1", "Intro");           // 10 + 5 = 15
        cours.Paragraphe p1 = new cours.Paragraphe("P1", "Note", "Contenu");      // 2 + 4 + 7 = 13
        cours.Section sous = new cours.Section("Section 1.1", "Detail");           // 11 + 6 = 17
        cours.Paragraphe p2 = new cours.Paragraphe("P2", "Suite", "Imbriqué");    // 2 + 5 + 8 = 15
        assert p1.longueur() == 13 : "feuille";
        sous.ajout(p2);
        assert sous.longueur() == 32 : "section simple : " + sous.longueur();
        chap.ajout(p1);
        chap.ajout(sous);
        assert chap.longueur() == 15 + 13 + 32 : "composite imbriqué : " + chap.longueur();
        chap.retrait(0);
        assert chap.longueur() == 15 + 32 : "après retrait";
        refuse(() -> p1.ajout(p2), "ajout sur une feuille");
        refuse(() -> p1.retrait(0), "retrait sur une feuille");
    }

    private static void verifierModifie() {
        modifie.Section chap = new modifie.Section("Chapitre 1", "Intro");        // 15
        modifie.Illustration fig = new modifie.Illustration("Fig 1", "UML", "Diagramme", 50); // 5+3+9+50 = 67
        assert fig.longueur() == 67 : "illustration : " + fig.longueur();
        chap.ajout(fig);
        assert chap.longueur() == 15 + 67 : "section avec illustration";
        refuse(() -> fig.ajout(fig), "ajout sur une illustration");
    }

    private static void verifierExercice() {
        exercice.Dossier racine = new exercice.Dossier("racine");
        exercice.Dossier sous = new exercice.Dossier("sous");
        exercice.ElementSysteme pdf = new exercice.FichierPdf("a.pdf");
        exercice.ElementSysteme txt = new exercice.FichierTxt("b.txt");
        racine.ajouter(pdf);
        racine.ajouter(sous);
        sous.ajouter(txt);
        assert racine.obtenir(0) == pdf : "obtenir(0)";
        assert racine.obtenir(1) == sous : "obtenir(1)";
        assert sous.obtenir(0) == txt : "obtenir dans le sous-dossier";
        racine.supprimer(pdf);
        assert racine.obtenir(0) == sous : "suppression";
        refuse(() -> pdf.ajouter(txt), "ajouter dans un fichier");
        refuse(() -> txt.obtenir(0), "obtenir dans un fichier");
        refuse(() -> racine.obtenir(5), "index hors limites");
    }

    private static void refuse(Runnable action, String cas) {
        try {
            action.run();
            assert false : "aurait dû être refusé : " + cas;
        } catch (UnsupportedOperationException | IndexOutOfBoundsException attendu) {
            // comportement attendu
        }
    }
}
