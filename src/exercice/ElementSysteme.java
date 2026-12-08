package exercice;

public abstract class ElementSysteme {
    protected String nom;
    protected String type;

    public ElementSysteme(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public abstract void decrire(String indentation);

    public void ajouter(ElementSysteme element) {
        throw new UnsupportedOperationException("Impossible d'ajouter un élément à un fichier.");
    }

    public void supprimer(ElementSysteme element) {
        throw new UnsupportedOperationException("Impossible de supprimer un élément d'un fichier.");
    }

    public ElementSysteme obtenir(int index) {
        throw new UnsupportedOperationException("Un fichier ne contient pas de sous-éléments.");
    }
}