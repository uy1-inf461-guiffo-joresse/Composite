package cours;

public class Paragraphe extends Texte {
    private String contenu;

    public Paragraphe(String titre, String preambule, String contenu) {
        super(titre, preambule);
        this.contenu = contenu;
    }

    @Override
    public int longueur() {
        return titre.length() + preambule.length() + contenu.length();
    }
}