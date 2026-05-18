package pi_doo.sgbd.condition;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.Valeur;

/**
 * Interface représentant un opérande qui peut être évalué sur une ligne et un schéma
 */
interface Operande {
    public Valeur evaluer(Ligne ligne, Schema schema);
}