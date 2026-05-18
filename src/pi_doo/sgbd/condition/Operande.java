package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

/**
 * Interface représentant une opérande dans une condition. Une opérande peut être soit une colonne, soit une valeur.
 */

interface Operande {

    /**
     * Évalue l'opérande et retourne sa valeur.
     * 
     * @param ligne  La ligne de données utilisée pour l'évaluation.
     * @param schema  Le schéma de la table utilisée pour l'évaluation.
     * @return La valeur de l'opérande.
     */
    public Valeur evaluer(Ligne ligne, Schema schema);
}