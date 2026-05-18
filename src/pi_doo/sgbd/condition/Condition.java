package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

/**
 * Interface représentant une condition qui peut être évaluée sur une ligne et un schéma
 */
public interface Condition {
    public boolean evaluer(Ligne ligne, Schema schema);
}