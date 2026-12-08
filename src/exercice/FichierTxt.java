package exercice;

public class FichierTxt extends ElementSysteme {
    public FichierTxt(String nom) {
        super(nom, "txt");
    }

    @Override
    public void decrire(String indentation) {
        System.out.println(indentation + "- Fichier : " + nom + " [type: " + type + "]");
    }
}