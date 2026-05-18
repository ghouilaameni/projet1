package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.Valeur;

/**
 * Représente un opérande correspondant à une valeur
 */
public class OperandeValeur implements Operande {
    private Valeur valeur;
    /**
     * Constructeur de la classe OperandeValeur.
     * 
     * @param valeur La valeur de l'opérande.
     */

    /**
     * Constructeur de la classe
     * 
     * @param valeur la valeur de l'opérande
     */
    public OperandeValeur(Valeur valeur){
        this.valeur = valeur;
    }

    /**
<<<<<<< HEAD
     * Évalue l'opérande en retournant la valeur correspondante
     *
     * @param ligne la ligne à évaluer
     * @param schema le schéma de la table à laquelle appartient la ligne
     * @return la valeur de l'opérande
     */
=======
     * Évalue l'opérande en retournant sa valeur.
     * 
     * @param ligne  La ligne de données utilisée pour l'évaluation.
     * @param schema  Le schéma de la table utilisée pour l'évaluation.
     * @return La valeur de l'opérande.
     */

>>>>>>> 5788195a90be4fa7afba0b5f4a0d68fd949483c3
    public Valeur evaluer(Ligne ligne, Schema schema){
        return this.valeur;
    }
}