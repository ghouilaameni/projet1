package pi_doo.sgbd.modele;

import java.util.List;

import pi_doo.sgbd.exception.IndexHorsLimitesException;

public class Ligne {
    private List<Valeur> valeurs;

    public Ligne(List<Valeur> valeurs) {
        this.valeurs = valeurs;
    }
    
    public Valeur getValeur(int index) {
        if (index < 0 || index > this.valeurs.size()-1){
            throw new IndexHorsLimitesException(String.format("Indice %d invalide pour une ligne de taille %d", index, this.valeurs.size()));
        }
        return this.valeurs.get(index);
    }

    public List<Valeur> getValeurs() {
        return this.valeurs;
    }

    // TODO Passer par un StringBuilder
    public void afficher() {
        System.out.print("Ligne: ");
        for (Valeur v : this.valeurs) {
            System.out.print(v.getValeur() + " ");
        }
        System.out.println();
    }
}