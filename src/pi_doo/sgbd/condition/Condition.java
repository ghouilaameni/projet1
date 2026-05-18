package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

/**
 * Interface représentant une condition dans une requête SQL.
 */

public interface Condition {
    public boolean evaluer(Ligne ligne, Schema schema);
}