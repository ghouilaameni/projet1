package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.exception.ConditionInvalideException;
/**
 * Représente une condition logique composée de deux conditions et d'un opérateur logique.
 */

public class ConditionLogique implements Condition {
    private Condition gauche;
    private Condition droite;
    private OperateurLogique operateur;

    /**
     * Constructeur de la classe ConditionLogique.
     * 
     * @param gauche La condition de gauche.
     * @param operateur L'opérateur logique.
     * @param droite La condition de droite.
     */
    public ConditionLogique(Condition gauche, OperateurLogique operateur, Condition droite) {
        this.gauche = gauche;
        this.droite = droite;
        this.operateur = operateur;
    }

    /**
     * Évalue la condition logique en retournant un booléen.
     * 
     * @param ligne  La ligne de données utilisée pour l'évaluation.
     * @param schema  Le schéma de la table utilisée pour l'évaluation.
     * @return Le résultat de l'évaluation de la condition logique.
     */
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