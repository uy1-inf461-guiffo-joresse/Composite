package exercice;

import java.util.ArrayList;
import java.util.List;

public class Dossier extends ElementSysteme {
    private List<ElementSysteme> contenu = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "dossier");
    }

    @Override
    public void ajouter(ElementSysteme element) {
        contenu.add(element);
    }

    @Override
    public void supprimer(ElementSysteme element) {
        contenu.remove(element);
    }

    @Override
    public ElementSysteme obtenir(int index) {
        return contenu.get(index);
    }

    @Override
    public void decrire(String indentation) {
        System.out.println(indentation + "+ Dossier : " + nom + " [type: " + type + "]");
        for (ElementSysteme elem : contenu) {
            elem.decrire(indentation + "   ");
        }
    }
}