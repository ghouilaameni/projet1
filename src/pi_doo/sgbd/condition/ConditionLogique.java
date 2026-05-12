package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.exception.ConditionInvalideException;

public class ConditionLogique implements Condition {
    private Condition gauche;
    private Condition droite;
    private OperateurLogique operateur;

    public ConditionLogique(Condition gauche, OperateurLogique operateur, Condition droite) {
        this.gauche = gauche;
        this.droite = droite;
        this.operateur = operateur;
    }

    public boolean evaluer(Ligne ligne, Schema schema) {
        boolean valGauche = this.gauche.evaluer(ligne, schema);
        boolean valDroite = this.droite.evaluer(ligne, schema);
        return switch (this.operateur) {
            case ET -> valGauche && valDroite;
            case OU -> valGauche || valDroite;
            default -> throw new ConditionInvalideException("Opérateur logique invalide: " + this.operateur);
        };
    }
}