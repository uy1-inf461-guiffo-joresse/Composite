package modifie;

public abstract class Texte {
    protected String titre;
    protected String preambule;

    public Texte(String titre, String preambule) {
        this.titre = titre;
        this.preambule = preambule;
    }

    public abstract int longueur();

    public abstract void afficher(String indentation);

    public void ajout(Texte txt) {
        throw new UnsupportedOperationException("Opération non supportée sur une feuille.");
    }

    public void retrait(int index) {
        throw new UnsupportedOperationException("Opération non supportée sur une feuille.");
    }
}