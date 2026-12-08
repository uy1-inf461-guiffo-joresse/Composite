package exercice;

public class FichierPdf extends ElementSysteme {
    public FichierPdf(String nom) {
        super(nom, "pdf");
    }

    @Override
    public void decrire(String indentation) {
        System.out.println(indentation + "- Fichier : " + nom + " [type: " + type + "]");
    }
}