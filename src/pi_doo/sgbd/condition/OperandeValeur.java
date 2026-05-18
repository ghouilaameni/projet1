package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

/**
 * Représente une opérande de type valeur dans une condition.
 */
public class OperandeValeur implements Operande {
    private Valeur valeur;
    /**
     * Constructeur de la classe OperandeValeur.
     * 
     * @param valeur La valeur de l'opérande.
     */

    public OperandeValeur(Valeur valeur){
        this.valeur = valeur;
    }

    /**
     * Évalue l'opérande en retournant sa valeur.
     * 
     * @param ligne  La ligne de données utilisée pour l'évaluation.
     * @param schema  Le schéma de la table utilisée pour l'évaluation.
     * @return La valeur de l'opérande.
     */

    public Valeur evaluer(Ligne ligne, Schema schema){
        return this.valeur;
    }
}