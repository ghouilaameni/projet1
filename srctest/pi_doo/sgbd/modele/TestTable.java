package pi_doo.sgbd.modele;

import org.junit.Test;
import org.junit.BeforeClass;
import org.junit.Before;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.hasSize;

import static org.hamcrest.MatcherAssert.assertThat;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TestTable {
    private static List<Colonne> listColonnes;
    private static List<Colonne> listColonnes2;
    private static List<Valeur> listValeurs;
    private static List<Valeur> listValeurs2;
    private static Schema schema;
    private Table table;

    @BeforeClass
    public static void beforeClass() {
        TestTable.listColonnes = Collections.unmodifiableList(Arrays.asList(
                new Colonne("ColonneTest", TypeColonne.INT),
                new Colonne("ColonneTest2", TypeColonne.VARCHAR)
        ));

        TestTable.listValeurs = Collections.unmodifiableList(Arrays.asList(
                new Valeur(TypeColonne.INT, 42),
                new Valeur(TypeColonne.VARCHAR, "Test")
        ));

        TestTable.listColonnes2 = Collections.unmodifiableList(Arrays.asList(
                new Colonne("ColonneTest3", TypeColonne.INT),
                new Colonne("ColonneTest4", TypeColonne.VARCHAR),
                new Colonne("Serial1", TypeColonne.SERIAL),
                new Colonne("Serial2", TypeColonne.SERIAL),
                new Colonne("ColonneTest5", TypeColonne.VARCHAR)
        ));

        TestTable.listValeurs2 = Collections.unmodifiableList(Arrays.asList(
                new Valeur(TypeColonne.INT, 42),
                new Valeur(TypeColonne.VARCHAR, "Test2"),
                new Valeur(TypeColonne.VARCHAR, "Test3")
        ));

        TestTable.schema = new Schema(TestTable.listColonnes);
    }

    @Before
    public void beforeTest() {
        TestTable.table = new Table("TableTest", TestTable.schema);
    }

    @Test
    public void testTableGetIdTable() {
        assertThat(TestTable.table.getIdTable(), equalTo("TableTest"));
    }

    @Test
    public void testTableGetSchema() {
        assertThat(TestTable.table.getSchema(), equalTo(TestTable.schema));
    }

    @Test
    public void testTableInserer() {
        TestTable.table.inserer(
            TestTable.listColonnes,
            TestTable.listValeurs
        );
        assertThat(TestTable.table.getLignes(), hasSize(1));
        Ligne ligne1 = TestTable.table.getLignes().get(0);
        assertThat(ligne1.getValeur(TestTable.table.getSchema().getIndexColonne("ColonneTest")).getInt(), equalTo(42));
        assertThat(ligne1.getValeur(TestTable.table.getSchema().getIndexColonne("ColonneTest2")).getString(), equalTo("Test"));

        Table table2 = new Table("TableTest2", new Schema(TestTable.listColonnes2));
        table2.inserer(
            Arrays.asList(
                new Colonne("ColonneTest3", TypeColonne.INT),
                new Colonne("ColonneTest4", TypeColonne.VARCHAR),
                new Colonne("ColonneTest5", TypeColonne.VARCHAR)
            ),
             TestTable
            TestTable.listValeurs2
        );
        assertThat(table2.getLignes(), hasSize(1));
        Ligne ligne2 = table2.getLignes().get(0);
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("ColonneTest3")).getInt(), equalTo(42));
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("Serial1")).getString(), equalTo(0));
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("Serial2")).getString(), equalTo(0));
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("ColonneTest4")).getString(), equalTo("Test2"));
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("ColonneTest5")).getString(), equalTo("Test3"));
    }

    @Test(expected=InsertException.class)
    public void testTableInsererException() {
        TestTable.table.inserer(
            TestTable.listColonnes,
            TestTable.listValeurs2
        );
    }

    @Test(expected=InsertException.class)
    public void testTableInsererException2() {
        TestTable.table.inserer(
            TestTable.listColonnes2,
            TestTable.listValeurs2
        );
    }

    @Test(expected=InsertException.class)
    public void testTableInsererException3() {
        TestTable.table.inserer(
            Arrays.asList(
                new Colonne("ColonneTest3", TypeColonne.INT),
                new Colonne("ColonneTest4", TypeColonne.VARCHAR)
            ),
            Arrays.asList(
                new Valeur(TypeColonne.INT, 42),
                new Valeur(TypeColonne.VARCHAR, "Test2")
            )
        );
    }

    @Test
    public void testTableGetLignes() {
        assertThat(TestTable.table.getLignes(), hasSize(0));
        Ligne ligne1 = new Ligne(TestTable.listValeurs);
        TestTable.table.inserer(TestTable.listColonnes, TestTable.listValeurs);
        assertThat(TestTable.table.getLignes(), hasSize(1));
        assertThat(TestTable.table.getLignes().get(0), equalTo(ligne1));
    }

    @Test
    public void testTableSupprimer() {
        TestTable.table.inserer(TestTable.listColonnes, TestTable.listValeurs);
        TestTable.table.inserer(TestTable.listColonnes, Arrays.asList(
            new Valeur(TypeColonne.INT, 43),
            new Valeur(TypeColonne.VARCHAR, "Test2")
        ));
        
        assertThat(TestTable.table.getLignes(), hasSize(2));
        int nb = TestTable.table.supprimer(new ConditionComparaison(
            new OperandeColonne("ColonneTest"),
            new OperandeValeur(new Valeur(TypeColonne.INT, 42)),
            OperateurComparaison.EGAL
        ));
        assertThat(TestTable.table.getLignes(), hasSize(1));
        assertThat(nb, equalTo(1));

        nb = TestTable.table.supprimer(new ConditionComparaison(
            new OperandeColonne("ColonneTest"),
            new OperandeValeur(new Valeur(TypeColonne.INT, 100)),
            OperateurComparaison.SUPERIEUR
        ));
        assertThat(TestTable.table.getLignes(), hasSize(1));
        assertThat(nb, equalTo(0));
    }
}