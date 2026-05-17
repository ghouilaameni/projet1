package pi_doo.sgbd.condition;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.Test;

import java.util.Arrays;
import java.util.LinkedHashSet;

import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.TypeColonne;
import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Colonne;
import pi_doo.sgbd.exception.TypeIncompatibleException;

public class TestConditionLogique {
    @Test
    public void testConditionLogiqueEvaluer() {
        ConditionComparaison conditionComparaison1 = new ConditionComparaison(
            new OperandeColonne("age"),
            OperateurComparaison.SUPERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.INT, 30))
        );
        ConditionComparaison conditionComparaison2 = new ConditionComparaison(
            new OperandeColonne("age"),
            OperateurComparaison.INFERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.INT, 40))
        );
        ConditionLogique conditionLogiqueAnd = new ConditionLogique(
            conditionComparaison1,
            OperateurLogique.ET,
            conditionComparaison2
        );
        ConditionLogique conditionLogiqueOr = new ConditionLogique(
            conditionComparaison1,
            OperateurLogique.OU,
            conditionComparaison2
        );

        Schema schema = new Schema(new LinkedHashSet<>(Arrays.asList(new Colonne("age", TypeColonne.INT))));
        Ligne ligne = new Ligne(Arrays.asList(new Valeur(TypeColonne.INT, 35)));

        assertThat(conditionLogiqueAnd.evaluer(ligne, schema), equalTo(true));
        assertThat(conditionLogiqueOr.evaluer(ligne, schema), equalTo(true));

        Ligne ligne2 = new Ligne(Arrays.asList(new Valeur(TypeColonne.INT, 25)));
        assertThat(conditionLogiqueAnd.evaluer(ligne2, schema), equalTo(false));
        assertThat(conditionLogiqueOr.evaluer(ligne2, schema), equalTo(true));
    }
}