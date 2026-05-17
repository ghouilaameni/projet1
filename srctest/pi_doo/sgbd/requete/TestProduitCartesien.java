package pi_doo.sgbd.requete;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.hasProperty;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

import pi_doo.sgbd.modele.Table;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.Colonne;
import pi_doo.sgbd.modele.TypeColonne;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.exception.SelectionException;

public class TestProduitCartesien {
    private static Table table1;
    private static Table table2;
    private static Table table3;

    @BeforeClass
    public static void beforeTest() {
        TestProduitCartesien.table1 = new Table(
            "TableTest1",
            new Schema(
                new LinkedHashSet<>(Arrays.asList(
                    new Colonne("C1", TypeColonne.SERIAL),
                    new Colonne("C2", TypeColonne.VARCHAR)
                ))
            )
        );

        TestProduitCartesien.table2 = new Table(
            "TableTest2",
            new Schema(
                new LinkedHashSet<>(Arrays.asList(
                    new Colonne("C3", TypeColonne.SERIAL),
                    new Colonne("C4", TypeColonne.INT)
                ))
            )
        );

        TestProduitCartesien.table3 = new Table(
            "TableTest3",
            new Schema(
                new LinkedHashSet<>(Arrays.asList(
                    new Colonne("C5", TypeColonne.INT),
                    new Colonne("C6", TypeColonne.VARCHAR)
                ))
            )
        );

        for (int i = 0; i < 3; i++) {
            TestProduitCartesien.table1.insererLigne(
                Arrays.asList("C2"),
                Arrays.asList(new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i)))
            );
            TestProduitCartesien.table2.insererLigne(
                Arrays.asList("C4"),
                Arrays.asList(new Valeur(TypeColonne.INT, i))
            );
            TestProduitCartesien.table3.insererLigne(
                Arrays.asList("C5", "C6"),
                Arrays.asList(
                    new Valeur(TypeColonne.INT, i),
                    new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i))
                )
            );
        }
    }

    @Test
    public void testProduitCartesien() {
        LinkedHashMap<String, Table> tables = new LinkedHashMap<>();
        tables.put("T1", TestProduitCartesien.table1);
        tables.put("T2", TestProduitCartesien.table2);
        tables.put("T3", TestProduitCartesien.table3);
        Table result = ProduitCartesien.produitCartesien(tables);

        assertThat(result.getSchema().getColonnes(), hasSize(6));
        assertThat(result.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("T1.C1")),
            hasProperty("idColonne", equalTo("T1.C2")),
            hasProperty("idColonne", equalTo("T2.C3")),
            hasProperty("idColonne", equalTo("T2.C4")),
            hasProperty("idColonne", equalTo("T3.C5")),
            hasProperty("idColonne", equalTo("T3.C6"))
        ));
        assertThat(result.getLignes(), hasSize(27));

        LinkedHashMap<String, Table> tables2 = new LinkedHashMap<>();
        tables2.put("T2", TestProduitCartesien.table2);
        tables2.put("T3", TestProduitCartesien.table3);
        tables2.put("T1", TestProduitCartesien.table1);
        Table result2 = ProduitCartesien.produitCartesien(tables2);
        assertThat(result2.getSchema().getColonnes(), hasSize(6));
        assertThat(result2.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("T2.C3")),
            hasProperty("idColonne", equalTo("T2.C4")),
            hasProperty("idColonne", equalTo("T3.C5")),
            hasProperty("idColonne", equalTo("T3.C6")),
            hasProperty("idColonne", equalTo("T1.C1")),
            hasProperty("idColonne", equalTo("T1.C2"))
        ));
        assertThat(result2.getLignes(), hasSize(27));

        LinkedHashMap<String, Table> tables3 = new LinkedHashMap<>();
        tables3.put(TestProduitCartesien.table1.getIdTable(), TestProduitCartesien.table1);
        tables3.put(TestProduitCartesien.table2.getIdTable(), TestProduitCartesien.table2);
        tables3.put(TestProduitCartesien.table3.getIdTable(), TestProduitCartesien.table3);
        Table result3 = ProduitCartesien.produitCartesien(tables3);

        assertThat(result3.getSchema().getColonnes(), hasSize(6));
        assertThat(result3.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("TableTest1.C1")),
            hasProperty("idColonne", equalTo("TableTest1.C2")),
            hasProperty("idColonne", equalTo("TableTest2.C3")),
            hasProperty("idColonne", equalTo("TableTest2.C4")),
            hasProperty("idColonne", equalTo("TableTest3.C5")),
            hasProperty("idColonne", equalTo("TableTest3.C6"))
        ));
    }

    @Test
    public void testProduitCartesienUneTable() {
        LinkedHashMap<String, Table> tables = new LinkedHashMap<>();
        tables.put("T1", TestProduitCartesien.table1);
        Table result = ProduitCartesien.produitCartesien(tables);

        assertThat(result.getSchema().getColonnes(), hasSize(2));
        assertThat(result.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("T1.C1")),
            hasProperty("idColonne", equalTo("T1.C2"))
        ));
        assertThat(result.getLignes(), hasSize(3));

        LinkedHashMap<String, Table> tables2 = new LinkedHashMap<>();
        tables2.put(TestProduitCartesien.table2.getIdTable(), TestProduitCartesien.table2);
        Table result2 = ProduitCartesien.produitCartesien(tables2);

        assertThat(result2.getSchema().getColonnes(), hasSize(2));
        assertThat(result2.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("C3")),
            hasProperty("idColonne", equalTo("C4"))
        ));
    }

    @Test
    public void testProduitCartesienAutoJointure() {
        LinkedHashMap<String, Table> tables = new LinkedHashMap<>();
        tables.put("T1", TestProduitCartesien.table1);
        tables.put("T2", TestProduitCartesien.table1);
        Table result = ProduitCartesien.produitCartesien(tables);

        assertThat(result.getSchema().getColonnes(), hasSize(4));
        assertThat(result.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("T1.C1")),
            hasProperty("idColonne", equalTo("T1.C2")),
            hasProperty("idColonne", equalTo("T2.C1")),
            hasProperty("idColonne", equalTo("T2.C2"))
        ));
        assertThat(result.getLignes(), hasSize(9));
    }

    @Test(expected = SelectionException.class)
    public void testProduitCartesienAucuneTable() {
        LinkedHashMap<String, Table> tables = new LinkedHashMap<>();
        ProduitCartesien.produitCartesien(tables);
    }
}