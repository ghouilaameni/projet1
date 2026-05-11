package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;

interface Operande {
    public Valeur evaluer(Ligne ligne, Schema schema);
}