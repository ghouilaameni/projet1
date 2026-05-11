package pi_doo.sgbd.modele;

import org.junit.Test;
import org.junit.BeforeClass;
import org.junit.Before;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.containsInAnyOrder;

import static org.hamcrest.MatcherAssert.assertThat;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import pi_doo.sgbd.exception.TableInexistanteException;
import pi_doo.sgbd.exception.TableDejaExistanteException;
import pi_doo.sgbd.exception.NombreValeursInvalideException;
import pi_doo.sgbd.exception.ColonneInexistanteException;
import pi_doo.sgbd.exception.LigneException;
import pi_doo.sgbd.exception.TableException;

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
    public void beforeTest() throws TableException {
        this.base = new Base("TestBase");
        this.base.creerTable(
            "TableTest",
            new Schema(TestBase.listColonnes1)
        );
    }

    @Test
    public void testBaseCreerTable() throws TableException {
        assertThat(this.base.creerTable(
            "TableTest2",
            new Schema(TestBase.listColonnes2)
        ), is(notNullValue()));

        assertThat(this.base.getTable("TableTest2"), is(notNullValue()));
        assertThat(this.base.getTable("TableTest2").getIdTable(), equalTo("TableTest2"));
        assertThat(this.base.getTable("TableTest2").getSchema().getColonnes(), equalTo(TestBase.listColonnes2));
        assertThat(this.base.getTable("TableTest2").getSchema().getColonnes(), hasSize(TestBase.listColonnes2.size()));
    }

    @Test(expected=TableDejaExistanteException.class)
    public void testTableDejaExistanteException() throws TableException {
        this.base.creerTable(
                "TableTest",
                new Schema(TestBase.listColonnes2)
        );
    }

    @Test
    public void testBaseContientTable() {
        assertThat(this.base.contientTable("TableTest"), is(true));
        assertThat(this.base.contientTable("TableInexistante"), is(false));
    }

    @Test
    public void testBaseGetTable() {
        assertThat(this.base.getTable("TableTest"), is(notNullValue()));
    }

    @Test(expected=TableInexistanteException.class)
    public void testTableInexistanteException() {
        this.base.getTable("TableInexistante");
    }

    // TODO Corriger les gets
    @Test
    public void testBaseGetTables() throws TableException {
        assertThat(this.base.getTables(), hasSize(1));
        assertThat(this.base.getTables().get(0).getIdTable(), equalTo("TableTest"));

        this.base.creerTable(
            "TableTest2",
            new Schema(TestBase.listColonnes2)
        );

        assertThat(this.base.getTables(), hasSize(2));
        assertThat(this.base.getTables().get(1).getIdTable(), equalTo("TableTest"));
        assertThat(this.base.getTables().get(0).getIdTable(), equalTo("TableTest2"));
    }

    @Test
    public void testBaseListerTables() throws TableException {
        assertThat(this.base.listerTables(), equalTo(List.of("TableTest")));

        this.base.creerTable(
            "TableTest2",
            new Schema(TestBase.listColonnes2)
        );

        assertThat(this.base.listerTables(), containsInAnyOrder("TableTest", "TableTest2"));
    }

    @Test
    public void testBaseSupprimerTable() throws TableInexistanteException {
        assertThat(this.base.contientTable("TableTest"), is(true));

        this.base.supprimerTable("TableTest");

        assertThat(this.base.contientTable("TableTest"), is(false));
    }

    @Test(expected=TableInexistanteException.class)
    public void testSupprimerTableInexistanteException() throws TableInexistanteException {
        this.base.supprimerTable("TableInexistante");
    }

    @Test
    public void testBaseInserer() throws TableInexistanteException, NombreValeursInvalideException, ColonneInexistanteException, LigneException, TableException {
        List<Valeur> valeurs1 = Arrays.asList(
            new Valeur(TypeColonne.INT, 1),
            new Valeur(TypeColonne.VARCHAR, "Test")
        );
        List<Valeur> valeurs2 = Arrays.asList(
            new Valeur(TypeColonne.INT, 2),
            new Valeur(TypeColonne.VARCHAR, "Test2")
        );
        Ligne ligne1 = new Ligne(valeurs1);
        Ligne ligne2 = new Ligne(valeurs2);

        Base base2 = new Base("TestBaseInserer");
        base2.creerTable(
            "TableTest",
            new Schema(TestBase.listColonnes2)
        );

        base2.inserer(
            "TableTest",
            Arrays.asList("ColonneTest3", "ColonneTest4"),
            valeurs1
        );

        base2.inserer(
            "TableTest",
            Arrays.asList("ColonneTest3", "ColonneTest4"),
            valeurs2
        );

        Table table = base2.getTable("TableTest");
        Schema schema = table.getSchema();
        assertThat(table.getLignes(), hasSize(2));
        assertThat(table.getLignes().get(0).getValeur(schema.getIndexColonne("ColonneTest3")).getInt(), equalTo(1));
        assertThat(table.getLignes().get(0).getValeur(schema.getIndexColonne("ColonneTest4")).getString(), equalTo("Test"));
        assertThat(table.getLignes().get(1).getValeur(schema.getIndexColonne("ColonneTest3")).getInt(), equalTo(2));
        assertThat(table.getLignes().get(1).getValeur(schema.getIndexColonne("ColonneTest4")).getString(), equalTo("Test2"));
    }

    //TODO : ajouter des tests pour les autres méthodes de Base Filtrer, Supprimer, Projeter
}