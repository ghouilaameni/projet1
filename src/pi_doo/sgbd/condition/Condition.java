package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

/**
 * Interface représentant une condition qui peut être évaluée sur une ligne et un schéma
 */
public interface Condition {
    /**
     * Évalue la condition en fonction d'une ligne et d'un schéma
     *
     * @param ligne la ligne à évaluer
     * @param schema le schéma de la table à laquelle appartient la ligne
     * @return true si la condition est satisfaite, false sinon
     */
    public boolean evaluer(Ligne ligne, Schema schema);
}