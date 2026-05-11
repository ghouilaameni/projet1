package pi_doo.sgbd.modele;

import org.junit.Test;
import org.junit.BeforeClass;
import org.junit.Before;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.hasSize;

import static org.hamcrest.MatcherAssert.assertThat;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import pi_doo.sgbd.exception.TableInexistanteException;
import pi_doo.sgbd.exception.TableDejaExistanteException;

public class TestBase {
    private static List<Colonne> listColonnes1;
    private static List<Colonne> listColonnes2;
    private Base base;

    @BeforeClass
    public static void beforeClass() {
        TestBase.listColonnes1 = Collections.unmodifiableList(Arrays.asList(
                new Colonne("ColonneTest", TypeColonne.SERIAL),
                new Colonne("ColonneTest2", TypeColonne.VARCHAR)
        ));

        TestBase.listColonnes2 = Collections.unmodifiableList(Arrays.asList(
                new Colonne("ColonneTest3", TypeColonne.INT),
                new Colonne("ColonneTest4", TypeColonne.VARCHAR)
        ));
    }

    @Before
    public void beforeTest() {
        TestBase.base = new Base();
        TestBase.base.creerTable(
            "TableTest",
            new Schema(TestBase.listColonnes1)
        );
    }

    @Test
    public void testBaseCreerTable() {
        assertThat(TestBase.base.creerTable(
            "TableTest2",
            new Schema(TestBase.listColonnes2)
        ), is(notNullValue()));

        assertThat(TestBase.base.getTable("TableTest2"), is(notNullValue()));
        assertThat(TestBase.base.getTable("TableTest2").getIdTable(), equalTo("TableTest2"));
        assertThat(TestBase.base.getTable("TableTest2").getSchema().getColonnes(), equalTo(TestBase.listColonnes2));
        assertThat(TestBase.base.getTable("TableTest2").getSchema().getColonnes(), hasSize(TestBase.listColonnes2.size()));
    }

    @Test(expected=TableDejaExistanteException.class)
    public void testTableDejaExistanteException() {
        TestBase.base.creerTable(
                "TableTest",
                new Schema(TestBase.listColonnes2)
        );
    }

    @Test
    public void testBaseContientTable() {
        assertThat(TestBase.base.contientTable("TableTest"), is(true));
        assertThat(TestBase.base.contientTable("TableInexistante"), is(false));
    }

    @Test
    public void testBaseGetTable() {
        assertThat(TestBase.base.getTable("TableTest"), is(notNullValue()));
    }

    @Test(expected=TableInexistanteException.class)
    public void testTableInexistanteException() {
        TestBase.base.getTable("TableInexistante");
    }

    @Test
    public void testBaseGetTables() {
        assertThat(TestBase.base.getTables(), hasSize(1));
        assertThat(TestBase.base.getTables().get(0).getIdTable(), equalTo("TableTest"));

        TestBase.base.creerTable(
            "TableTest2",
            new Schema(TestBase.listColonnes2)
        );

        assertThat(TestBase.base.getTables(), hasSize(2));
        assertThat(TestBase.base.getTables().get(0).getIdTable(), equalTo("TableTest"));
        assertThat(TestBase.base.getTables().get(1).getIdTable(), equalTo("TableTest2"));
    }

    @Test
    public void testBaseListerTables() {
        assertThat(TestBase.base.listerTables(), equalTo(List.of("TableTest")));

        TestBase.base.creerTable(
            "TableTest2",
            new Schema(TestBase.listColonnes2)
        );

        assertThat(TestBase.base.listerTables(), equalTo(List.of("TableTest", "TableTest2")));
    }

    @Test
    public void testBaseSupprimerTable() {
        assertThat(TestBase.base.contientTable("TableTest"), is(true));

        TestBase.base.supprimerTable("TableTest");

        assertThat(TestBase.base.contientTable("TableTest"), is(false));
    }

    @Test(expected=TableInexistanteException.class)
    public void testSupprimerTableInexistanteException() {
        TestBase.base.supprimerTable("TableInexistante");
    }

    @Test
    public void testBaseInserer(){
        List<Valeur> valeurs1 = Arrays.asList(
            new Valeur(TypeColonne.SERIAL, 1),
            new Valeur(TypeColonne.VARCHAR, "Test")
        );
        List<Valeur> valeurs2 = Arrays.asList(
            new Valeur(TypeColonne.SERIAL, 2),
            new Valeur(TypeColonne.VARCHAR, "Test2")
        );
        Ligne ligne1 = new Ligne(valeurs1);
        Ligne ligne2 = new Ligne(valeurs2);

        TestBase.base.inserer("TableTest", Arrays.asList(ligne1, ligne2));

        Table table = TestBase.base.getTable("TableTest");
        Schema schema = table.getSchema();
        assertThat(table.getLignes(), hasSize(2));
        assertThat(table.getLignes().get(0).getValeur(schema.getIndexColonne("ColonneTest")).getInt(), equalTo(1));
        assertThat(table.getLignes().get(0).getValeur(schema.getIndexColonne("ColonneTest2")).getString(), equalTo("Test"));
        assertThat(table.getLignes().get(1).getValeur(schema.getIndexColonne("ColonneTest")).getInt(), equalTo(2));
        assertThat(table.getLignes().get(1).getValeur(schema.getIndexColonne("ColonneTest2")).getString(), equalTo("Test2"));
    }

    //TODO : ajouter des tests pour les autres méthodes de Base Filtrer, Supprimer, Projeter
}