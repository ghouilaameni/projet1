package pi_doo.sgbd.condition;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Arrays;
import java.util.LinkedHashSet;

import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.TypeColonne;
import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Colonne;
import pi_doo.sgbd.exception.TypeIncompatibleException;

public class TestConditionComparaison {
    private static ConditionComparaison conditionComparaisonSup;
    private static ConditionComparaison conditionComparaisonInf;
    private static ConditionComparaison conditionComparaisonEgal;
    private static Schema schema;
    private static Ligne ligne;

    @BeforeClass
    public static void beforeClass() {
        conditionComparaisonSup = new ConditionComparaison(
            new OperandeColonne("age"),
            OperateurComparaison.SUPERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.INT, 30))
        );
        conditionComparaisonInf = new ConditionComparaison(
            new OperandeColonne("age"),
            OperateurComparaison.INFERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.INT, 40))
        );
        conditionComparaisonEgal = new ConditionComparaison(
            new OperandeColonne("age"),
            OperateurComparaison.EGAL,
            new OperandeValeur(new Valeur(TypeColonne.INT, 35))
        );

        schema = new Schema(new LinkedHashSet<>(Arrays.asList(new Colonne("age", TypeColonne.INT))));
        ligne = new Ligne(Arrays.asList(new Valeur(TypeColonne.INT, 35)));
    }

    @Test
    public void testConditionComparaisonEvaluer() {
        assertThat(conditionComparaisonSup.evaluer(ligne, schema), equalTo(true));
        assertThat(conditionComparaisonInf.evaluer(ligne, schema), equalTo(true));
        assertThat(conditionComparaisonEgal.evaluer(ligne, schema), equalTo(true));
        Ligne ligne2 = new Ligne(Arrays.asList(new Valeur(TypeColonne.INT, 25)));
        assertThat(conditionComparaisonSup.evaluer(ligne2, schema), equalTo(false));
        assertThat(conditionComparaisonInf.evaluer(ligne2, schema), equalTo(true));
        assertThat(conditionComparaisonEgal.evaluer(ligne2, schema), equalTo(false));

        // Cas String
        ConditionComparaison conditionComparaisonString = new ConditionComparaison(
            new OperandeColonne("nom"),
            OperateurComparaison.SUPERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.VARCHAR, "Alice"))
        );
        Schema schemaString = new Schema(new LinkedHashSet<>(Arrays.asList(new Colonne("nom", TypeColonne.VARCHAR))));
        Ligne ligneString = new Ligne(Arrays.asList(new Valeur(TypeColonne.VARCHAR, "Bob")));
        assertThat(conditionComparaisonString.evaluer(ligneString, schemaString), equalTo(true));
    }

    @Test(expected=TypeIncompatibleException.class)
    public void testConditionComparaisonTypeIncompatible() {
        ConditionComparaison conditionComparaisonIncompatible = new ConditionComparaison(
            new OperandeColonne("age"),
            OperateurComparaison.SUPERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.VARCHAR, "trente"))
        );
        conditionComparaisonIncompatible.evaluer(ligne, schema);
    }

    @Test(expected=TypeIncompatibleException.class)
    public void testConditionComparaisonTypeIncompatible2() {
        Ligne ligneIncompatible = new Ligne(Arrays.asList(new Valeur(TypeColonne.VARCHAR, "Trente")));
        conditionComparaisonEgal.evaluer(ligneIncompatible, schema);
    }
}