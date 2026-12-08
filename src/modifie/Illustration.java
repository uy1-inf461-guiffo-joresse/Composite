package modifie;

public class Illustration extends Texte {
    private String legende;
    private int poidsEquivalent;

    public Illustration(String titre, String preambule, String legende, int poidsEquivalent) {
        super(titre, preambule);
        this.legende = legende;
        this.poidsEquivalent = poidsEquivalent;
    }

    @Override
    public int longueur() {
        return titre.length() + preambule.length() + legende.length() + poidsEquivalent;
    }

    @Override
    public void afficher(String indentation) {
        System.out.println(indentation + "- Illustration : " + titre + " [Légende: " + legende + "] (" + longueur() + " car.)");
    }
}