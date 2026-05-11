package pi_doo.sgbd.modele;
import pi_doo.sgbd.exception.ColonneInexistanteException;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;

/**
 * Représente le schéma d'une table, définissant les colonnes et leurs types.
 * Fournit des méthodes pour accéder aux colonnes, vérifier la validité des valeurs et gérer les erreurs liées aux colonnes.
 */
public class Schema {
    private List<Colonne> colonnes;


    /* Crée un schéma à partir d'une liste de colonnes. */

    public Schema(List<Colonne> colonnes) {
        this.colonnes = colonnes;
    }

    //TODO getIndexColonne d'une colonne inexistante throws exception

    /*Retourn l'index d'un colonne dans la liste des colonnes du schéma, ou -1 si la colonne n'existe pas. */

    public int getIndexColonne(String idColonne) throws ColonneInexistanteException {
         if (!contientColonne(idColonne)) {
            throw new ColonneInexistanteException("La colonne " + idColonne + " n'existe pas dans le schéma.");
        }

        for (int i = 0; i < colonnes.size(); i++) {
            if (colonnes.get(i).getIdColonne().equals(idColonne)) {
                return i;
            }
        }
        return -1;
    }

    /*Vérifie si une colonne avec l'identifiant donné existe dans le schéma. */

    public boolean contientColonne(String idColonne){
        for (Colonne colonne : colonnes) {
            if (colonne.getIdColonne().equals(idColonne)) {
                return true;
            }
        }
        return false; 
    }

    public Colonne getColonne(String idColonne) throws ColonneInexistanteException {
        if (!contientColonne(idColonne)) {
            throw new ColonneInexistanteException("La colonne " + idColonne + " n'existe pas dans le schéma.");
        }
        return colonnes.get(getIndexColonne(idColonne));
    }

    /*Retourne une liste non modifiable des colonnes du schéma. */

    public List<Colonne> getColonnes() {
        List<Colonne> cols = Collections.unmodifiableList(new ArrayList<>(this.colonnes));
        return cols;
    }
    
    /*Vérifie si une valeur est valide pour une colonne donnée en fonction de son type. */

    public boolean valeurValide(String idColonne, Valeur valeur)  {
        try {
            Colonne colonne = getColonne(idColonne);
            return colonne.getTypeColonne().equals(valeur.getType());
        } catch (ColonneInexistanteException e) {
            return false;
        }
    }

    public void afficher() {
        System.out.println("Schéma:");
        for (Colonne c : colonnes) {
            c.afficher();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Schéma: ");
        for (Colonne c : colonnes) {
            sb.append(c.getIdColonne()).append("(").append(c.getTypeColonne()).append(") ");
        }
        return sb.toString();
    }
}