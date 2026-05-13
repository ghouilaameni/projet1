package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

public class ConditionVrai implements Condition {
    public boolean evaluer(Ligne ligne, Schema schema) {
        return true;
    }
}