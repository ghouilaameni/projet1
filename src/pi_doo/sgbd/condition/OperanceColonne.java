package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

public class OperandeColonne implements Operande {
    private String idColonne;

    public OperandeColonne(String idColonne){
        this.idColonne = idColonne;
    }

    public Valeur evaluer(Ligne ligne, Schema schema){
        return ligne.getValeur(Schema.getIndexColonne(this.idColonne));
    }
}
