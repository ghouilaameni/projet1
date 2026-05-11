package pi_doo.sgbd.modele;
import java.util.List;
public class Ligne {
    private List<Valeur> valeurs;

    public Ligne(List<Valeur> valeurs) {
        this.valeurs = valeurs;
    }
    
    public Valeur getValeur(int index) {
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