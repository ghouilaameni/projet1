package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

public class OperandeValeur implements Operande {
    private Valeur valeur;

    public OperandeValeur(Valeur valeur){
        this.valeur = valeur;
    }

    public Valeur evaluer(Ligne ligne, Schema schema){
        return this.valeur;
    }
}