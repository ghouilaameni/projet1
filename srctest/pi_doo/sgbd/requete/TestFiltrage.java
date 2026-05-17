package pi_doo.sgbd.requete;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.hasProperty;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Arrays;
import java.util.LinkedHashSet;

import pi_doo.sgbd.modele.Table;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.Colonne;
import pi_doo.sgbd.modele.TypeColonne;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.condition.ConditionComparaison;
import pi_doo.sgbd.condition.OperateurComparaison;
import pi_doo.sgbd.condition.OperandeColonne;
import pi_doo.sgbd.condition.OperandeValeur;
import pi_doo.sgbd.exception.SelectionException;

public class TestFiltrage {
    private static Table table;

    @BeforeClass
    public static void beforeTest() {
        TestFiltrage.table = new Table(
            "TableTest",
            new Schema(
                new LinkedHashSet<>(Arrays.asList(
                    new Colonne("ColonneTest", TypeColonne.SERIAL),
                    new Colonne("ColonneTest2", TypeColonne.VARCHAR),
                    new Colonne("ColonneTest3", TypeColonne.INT)
                ))
            )
        );

        for (int i = 0; i < 3; i++) {
            TestFiltrage.table.insererLigne(
                Arrays.asList("ColonneTest2", "ColonneTest3"),
                Arrays.asList(
                    new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i)),
                    new Valeur(TypeColonne.INT, i)
                )
            );
        }
    }

    @Test
    public void testFiltrageAucunCondition() {
        Table result = Filtrage.filtrer(TestFiltrage.table, null);
        assertThat(result.getLignes(), hasSize(3));
    }

    @Test
    public void testFiltrageCondition() {
        Table result = Filtrage.filtrer(TestFiltrage.table, new ConditionComparaison(
            new OperandeColonne("ColonneTest3"),
            OperateurComparaison.SUPERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.INT, 0))
        ));
        assertThat(result.getLignes(), hasSize(2));

        result = Filtrage.filtrer(result, new ConditionComparaison(
            new OperandeColonne("ColonneTest"),
            OperateurComparaison.INFERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.SERIAL, 1000))
        ));
        assertThat(result.getLignes(), hasSize(2));

        result = Filtrage.filtrer(result, new ConditionComparaison(
            new OperandeColonne("ColonneTest2"),
            OperateurComparaison.EGAL,
            new OperandeValeur(new Valeur(TypeColonne.VARCHAR, "Test 1"))
        ));
        assertThat(result.getLignes(), hasSize(1));
    }

    @Test
    public void testFiltrageTout() {
        Table result = Filtrage.filtrer(TestFiltrage.table, new ConditionComparaison(
            new OperandeColonne("ColonneTest3"),
            OperateurComparaison.SUPERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.INT, 10000))
        ));
        assertThat(result.getLignes(), hasSize(0));
    }
}