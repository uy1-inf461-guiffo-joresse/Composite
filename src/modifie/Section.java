package modifie;

import java.util.ArrayList;
import java.util.List;

public class Section extends Texte {
    protected List<Texte> sousSection = new ArrayList<>();

    public Section(String titre, String preambule) {
        super(titre, preambule);
    }

    @Override
    public void ajout(Texte txt) {
        sousSection.add(txt);
    }

    @Override
    public void retrait(int index) {
        sousSection.remove(index);
    }

    @Override
    public int longueur() {
        int total = titre.length() + preambule.length();
        for (Texte t : sousSection) {
            total += t.longueur();
        }
        return total;
    }

    @Override
    public void afficher(String indentation) {
        System.out.println(indentation + "+ Section : " + titre + " [Total: " + longueur() + " car.]");
        for (Texte t : sousSection) {
            t.afficher(indentation + "   ");
        }
    }
}