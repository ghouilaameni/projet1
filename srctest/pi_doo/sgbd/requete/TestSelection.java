package pi_doo.sgbd.requete;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.hasProperty;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

import pi_doo.sgbd.modele.Base;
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
import pi_doo.sgbd.exception.TableInexistanteException;

public class TestSelection {
    private static Base base;
    private static Table table1;
    private static Table table2;
    private static LinkedHashMap<String, String> aliasTables;

    @BeforeClass
    public static void beforeTest() {
        TestSelection.base = new Base("BaseTest");
        TestSelection.base.creerTable(
            "Table1",
            new Schema(
                new LinkedHashSet<>(Arrays.asList(
                    new Colonne("C1", TypeColonne.SERIAL),
                    new Colonne("C2", TypeColonne.VARCHAR),
                    new Colonne("C3", TypeColonne.INT)
                ))
            )
        );

        TestSelection.table1 = TestSelection.base.getTable("Table1");

         for (int i = 0; i <= 2; i++) {
            TestSelection.table1.insererLigne(
                Arrays.asList("C2", "C3"),
                Arrays.asList(
                    new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i)),
                    new Valeur(TypeColonne.INT, i)
                )
            );
        }

        TestSelection.base.creerTable(
            "Table2",
            new Schema(
                new LinkedHashSet<>(Arrays.asList(
                    new Colonne("C4", TypeColonne.SERIAL),
                    new Colonne("C5", TypeColonne.VARCHAR)
                ))
            )
        );

        TestSelection.table2 = TestSelection.base.getTable("Table2");

        for (int i = 0; i <= 2; i++) {
            TestSelection.table2.insererLigne(
                Arrays.asList("C5"),
                Arrays.asList(
                    new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i))
                )
            );
        }

        TestSelection.aliasTables = new LinkedHashMap<>();
        TestSelection.aliasTables.put("T1", "Table1");
        TestSelection.aliasTables.put("T2", "Table2");
    }

    @Test
    public void testSelectionSansCondition() {
        Table resultat = Selection.selectionner(TestSelection.base, TestSelection.aliasTables, Arrays.asList("T1.C2", "T1.C3"), null);

        assertThat(resultat.getSchema().getColonnes(), hasSize(2));
        assertThat(resultat.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("T1.C2")),
            hasProperty("idColonne", equalTo("T1.C3"))
        ));
        assertThat(resultat.getLignes(), hasSize(9));
    }

    @Test
    public void testSelectionAvecCondition() {
        Table resultat = Selection.selectionner(TestSelection.base, TestSelection.aliasTables, Arrays.asList("T1.C2", "T2.C5"),
            new ConditionComparaison(
                new OperandeColonne("T2.C5"),
                OperateurComparaison.EGAL,
                new OperandeValeur(new Valeur(TypeColonne.VARCHAR, "Test 1"))
            )
        );

        assertThat(resultat.getSchema().getColonnes(), hasSize(2));
        assertThat(resultat.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("T1.C2")),
            hasProperty("idColonne", equalTo("T2.C5"))
        ));
        assertThat(resultat.getLignes(), hasSize(3));
    }

    @Test
    public void testSelectionEtoile() {
        Table resultat = Selection.selectionner(TestSelection.base, TestSelection.aliasTables, Arrays.asList("*"),
            new ConditionComparaison(
                new OperandeColonne("T2.C5"),
                OperateurComparaison.EGAL,
                new OperandeValeur(new Valeur(TypeColonne.VARCHAR, "Test 1"))
            )
        );

        assertThat(resultat.getSchema().getColonnes(), hasSize(5));
        assertThat(resultat.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("T1.C1")),
            hasProperty("idColonne", equalTo("T1.C2")),
            hasProperty("idColonne", equalTo("T1.C3")),
            hasProperty("idColonne", equalTo("T2.C4")),
            hasProperty("idColonne", equalTo("T2.C5"))
        ));
        assertThat(resultat.getLignes(), hasSize(3));
    }

    @Test(expected=TableInexistanteException.class)
    public void testSelectionTableInexistante() {
        LinkedHashMap<String, String> aliasTables = new LinkedHashMap<>();
        aliasTables.put("T1", "TableInexistante");
        Selection.selectionner(TestSelection.base, aliasTables, Arrays.asList("T1.C2", "T1.C4"), null);
    }
}