package pi_doo.sgbd.modele;
import pi_doo.sgbd.exception.ColonneInexistanteException;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;

public class Schema {
    private List<Colonne> colonnes;

    public Schema(List<Colonne> colonnes) {
        this.colonnes = colonnes;
    }

    //TODO getIndexColonne d'une colonne inexistante throws exception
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

    //TODO Utiliser directement colonnes.contains() Je n'ai pas compris comment 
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

    //TODO Faire en unmodifiableList ?
    public List<Colonne> getColonnes() {
        List<Colonne> cols = Collections.unmodifiableList(new ArrayList<>(this.colonnes));
        return cols;
    }
    
    public boolean valeurValide(String idColonne, Valeur valeur)  {
        try {
            Colonne colonne = getColonne(idColonne);
            return colonne.getTypeColonne().equals(valeur.getType());
        } catch (ColonneInexistanteException e) {
            return false;
        }
    }
}