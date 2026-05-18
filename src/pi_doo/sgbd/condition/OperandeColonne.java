package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

/**
 * Représente une opérande de type colonne dans une condition.
 */

public class OperandeColonne implements Operande {
    private String idColonne;

        /**
        * Constructeur de la classe OperandeColonne.
        * 
        * @param idColonne L'identifiant de la colonne de l'opérande.
        */
    public OperandeColonne(String idColonne){
        this.idColonne = idColonne;
    }

    /**
     * Évalue l'opérande en retournant la valeur de la colonne correspondante.
     * 
     * @param ligne  La ligne de données utilisée pour l'évaluation.
     * @param schema  Le schéma de la table utilisée pour l'évaluation.
     * @return La valeur de la colonne correspondante.
     */
    public Valeur evaluer(Ligne ligne, Schema schema){
        return ligne.getValeur(schema.getIndexColonne(this.idColonne));
    }
}