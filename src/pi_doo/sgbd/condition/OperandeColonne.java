package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.Valeur;

/**
 * Représente un opérande correspondant à une colonne
 */
public class OperandeColonne implements Operande {
    private String idColonne;

    /**
     * Constructeur de la classe
     * 
     * @param idColonne l'identifiant de la colonne
     */
    public OperandeColonne(String idColonne){
        this.idColonne = idColonne;
    }
/**
     * Évalue l'opérande en récupérant la valeur de la colonne correspondante dans la ligne
     *
     * @param ligne la ligne à évaluer
     * @param schema le schéma de la table à laquelle appartient la ligne
     * @return la valeur de la colonne correspondante dans la ligne
     */
    public Valeur evaluer(Ligne ligne, Schema schema){
        return ligne.getValeur(schema.getIndexColonne(this.idColonne));
    }
}