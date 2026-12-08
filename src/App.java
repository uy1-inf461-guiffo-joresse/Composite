public class App {
    public static void main(String[] args) {
        // 1. EXEMPLE DU COURS : Document (Section & Paragraphe)
        System.out.println("=== EXEMPLE DU COURS (Composite : Texte) ===");
        cours.Section chapitre1 = new cours.Section("Chapitre 1", "Intro");
        cours.Paragraphe p1 = new cours.Paragraphe("P1", "Note", "Contenu du premier paragraphe.");
        cours.Section sousSec = new cours.Section("Section 1.1", "Detail");
        cours.Paragraphe p2 = new cours.Paragraphe("P2", "Suite", "Contenu imbriqué.");

        sousSec.ajout(p2);
        chapitre1.ajout(p1);
        chapitre1.ajout(sousSec);
        System.out.println("Longueur totale du chapitre : " + chapitre1.longueur() + " caractères");

        // 2. EXEMPLE MODIFIE : Ajout de Illustration + afficher()
        System.out.println("\n=== EXEMPLE MODIFIE (Ajout de Illustration & Arborescence) ===");
        modifie.Section chapMod = new modifie.Section("Chapitre 1", "Intro");
        modifie.Paragraphe pm1 = new modifie.Paragraphe("P1", "Note", "Contenu du premier paragraphe.");
        modifie.Illustration fig1 = new modifie.Illustration("Fig 1", "UML", "Diagramme Composite", 50);
        modifie.Section sousSecMod = new modifie.Section("Section 1.1", "Detail");
        modifie.Paragraphe pm2 = new modifie.Paragraphe("P2", "Suite", "Contenu imbriqué.");

        sousSecMod.ajout(pm2);
        sousSecMod.ajout(fig1);
        chapMod.ajout(pm1);
        chapMod.ajout(sousSecMod);
        chapMod.afficher("");

        // 3. EXERCICE : Système de fichiers (Dossier, TXT, PDF)
        System.out.println("\n=== EXERCICE (Composite : Système de Fichiers) ===");
        exercice.Dossier racine = new exercice.Dossier("INF461");
        exercice.Dossier sousDossier = new exercice.Dossier("TP_Structuration");

        exercice.ElementSysteme f1 = new exercice.FichierPdf("Support_Cours.pdf");
        exercice.ElementSysteme f2 = new exercice.FichierTxt("notes.txt");
        exercice.ElementSysteme f3 = new exercice.FichierPdf("Rapport_Composite.pdf");

        sousDossier.ajouter(f2);
        sousDossier.ajouter(f3);
        racine.ajouter(f1);
        racine.ajouter(sousDossier);

        racine.decrire("");
    }
}