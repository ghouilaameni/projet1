package pi_doo.sgbd.modele;

import org.junit.Test;
import org.junit.BeforeClass;
import org.junit.Before;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.MatcherAssert.assertThat;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.LinkedHashSet;

import pi_doo.sgbd.condition.ConditionComparaison;
import pi_doo.sgbd.condition.OperandeColonne;
import pi_doo.sgbd.condition.OperandeValeur;
import pi_doo.sgbd.condition.OperateurComparaison;
import pi_doo.sgbd.exception.TableInexistanteException;
import pi_doo.sgbd.exception.TableDejaExistanteException;
import pi_doo.sgbd.exception.NombreValeursInvalideException;
import pi_doo.sgbd.exception.ColonneInexistanteException;
import pi_doo.sgbd.exception.LigneException;
import pi_doo.sgbd.exception.PersistanceException;
import pi_doo.sgbd.exception.TableException;

import java.io.File;

public class TestBase {
    private static LinkedHashSet<Colonne> setColonnes1;
    private static LinkedHashSet<Colonne> setColonnes2;
    private Base base;

    @BeforeClass
    public static void beforeClass() {
        TestBase.setColonnes1 = new LinkedHashSet<>(Arrays.asList(
                new Colonne("ColonneTest", TypeColonne.SERIAL),
                new Colonne("ColonneTest2", TypeColonne.VARCHAR)
        ));

        TestBase.setColonnes2 = new LinkedHashSet<>(Arrays.asList(
                new Colonne("ColonneTest3", TypeColonne.INT),
                new Colonne("ColonneTest4", TypeColonne.VARCHAR)
        ));
    }

    @Before
    public void beforeTest() {
        this.base = new Base("TestBase");
        this.base.creerTable(
            "TableTest",
            new Schema(TestBase.setColonnes1)
        );
    }

    @Test
    public void testBaseCreerTable() {
        assertThat(this.base.creerTable(
            "TableTest2",
            new Schema(TestBase.setColonnes2)
        ), is(notNullValue()));

        Table table = this.base.getTable("TableTest2");
        assertThat(table, is(notNullValue()));
        assertThat(table.getIdTable(), equalTo("TableTest2"));
        assertThat(table.getSchema().getColonnes(), hasSize(TestBase.setColonnes2.size()));
        assertThat(table.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("ColonneTest3")),
            hasProperty("idColonne", equalTo("ColonneTest4"))
        ));
    }

    @Test(expected=TableDejaExistanteException.class)
    public void testTableDejaExistanteException() {
        this.base.creerTable(
                "TableTest",
                new Schema(TestBase.setColonnes2)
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

    @Test
    public void testBaseGetTables() {
        assertThat(this.base.getTables(), hasSize(1));
        assertThat(this.base.getTables(), containsInAnyOrder(this.base.getTable("TableTest")));

        this.base.creerTable(
            "TableTest2",
            new Schema(TestBase.setColonnes2)
        );

        assertThat(this.base.getTables(), hasSize(2));
        assertThat(this.base.getTables(), containsInAnyOrder(this.base.getTable("TableTest"),
                                                                this.base.getTable("TableTest2")));
    }

    @Test
    public void testBaseListerTables() {
        assertThat(this.base.listerTables(), equalTo(List.of("TableTest")));

        this.base.creerTable(
            "TableTest2",
            new Schema(TestBase.setColonnes2)
        );

        assertThat(this.base.listerTables(), containsInAnyOrder("TableTest", "TableTest2"));
    }

    @Test
    public void testBaseSupprimerTable() {
        assertThat(this.base.contientTable("TableTest"), is(true));

        this.base.supprimerTable("TableTest");

        assertThat(this.base.contientTable("TableTest"), is(false));
    }

    @Test(expected=TableInexistanteException.class)
    public void testSupprimerTableInexistanteException() {
        this.base.supprimerTable("TableInexistante");
    }

    @Test
    public void testBaseInserer() {
        List<Valeur> valeurs1 = Arrays.asList(
            new Valeur(TypeColonne.INT, 1),
            new Valeur(TypeColonne.VARCHAR, "Test")
        );

        // Insertion dans le désordre
        Valeur valeur3 = new Valeur(TypeColonne.INT, 2);
        Valeur valeur4 = new Valeur(TypeColonne.VARCHAR, "Test2");
        List<Valeur> valeurs2 = Arrays.asList(valeur4, valeur3);

        Base base2 = new Base("TestBaseInserer");
        base2.creerTable("TableTest", new Schema(TestBase.setColonnes2));

        base2.insererLigne("TableTest", Arrays.asList("ColonneTest3", "ColonneTest4"), valeurs1);
        base2.insererLigne("TableTest", Arrays.asList("ColonneTest4", "ColonneTest3"), valeurs2);

        Table table = base2.getTable("TableTest");
        Schema schema = table.getSchema();
        List<Ligne> lignes = table.getLignes();
        assertThat(lignes, hasSize(2));
        assertThat(lignes, containsInAnyOrder(
            hasProperty("valeurs", equalTo(valeurs1)),
            hasProperty("valeurs", containsInAnyOrder(valeur3, valeur4))
        ));
    }

    @Test(expected=TableInexistanteException.class)
    public void testBaseInsererTableInexistanteException() {
        this.base.insererLigne(
            "TableInexistante",
            Arrays.asList("ColonneTest3", "ColonneTest4"),
            Arrays.asList(
                new Valeur(TypeColonne.INT, 1),
                new Valeur(TypeColonne.VARCHAR, "Test")
            )
        );
    }

    @Test
    public void testSauvegarderCharger() throws Exception {
        Base base2 = new Base("TestPersistance");
        base2.creerTable("TableTest", new Schema(TestBase.setColonnes2));
        base2.insererLigne(
            "TableTest",
            Arrays.asList("ColonneTest3", "ColonneTest4"),
            Arrays.asList(new Valeur(TypeColonne.INT, 42), new Valeur(TypeColonne.VARCHAR, "Alice"))
        );
        base2.insererLigne(
            "TableTest",
            Arrays.asList("ColonneTest3", "ColonneTest4"),
            Arrays.asList(new Valeur(TypeColonne.INT, 99), new Valeur(TypeColonne.VARCHAR, "Bob"))
        );

        File fichier = File.createTempFile("base_test", ".ser");
        fichier.deleteOnExit();

        base2.sauvegarder(fichier.getAbsolutePath());
        Base chargee = Base.charger(fichier.getAbsolutePath());

        assertThat(chargee.contientTable("TableTest"), is(true));
        Table table = chargee.getTable("TableTest");
        assertThat(table.getLignes(), hasSize(2));
        assertThat(table.getSchema().getColonnes(), hasSize(2));
        assertThat(table.getLignes().get(0).getValeurs(), equalTo(
            Arrays.asList(new Valeur(TypeColonne.INT, 42), new Valeur(TypeColonne.VARCHAR, "Alice"))
        ));
        assertThat(table.getLignes().get(1).getValeurs(), equalTo(
            Arrays.asList(new Valeur(TypeColonne.INT, 99), new Valeur(TypeColonne.VARCHAR, "Bob"))
        ));
    }

    @Test(expected=PersistanceException.class)
    public void testChargerFichierInexistant() {
        Base.charger("/tmp/fichier_inexistant_xyz.ser");
    }
}