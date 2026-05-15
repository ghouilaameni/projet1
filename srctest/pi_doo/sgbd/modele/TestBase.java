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

import static org.hamcrest.MatcherAssert.assertThat;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import pi_doo.sgbd.condition.ConditionComparaison;
import pi_doo.sgbd.condition.OperandeColonne;
import pi_doo.sgbd.condition.OperandeValeur;
import pi_doo.sgbd.condition.OperateurComparaison;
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
    public void beforeTest() {
        this.base = new Base("TestBase");
        this.base.creerTable(
            "TableTest",
            new Schema(TestBase.listColonnes1)
        );
    }

    @Test
    public void testBaseCreerTable() {
        assertThat(this.base.creerTable(
            "TableTest2",
            new Schema(TestBase.listColonnes2)
        ), is(notNullValue()));

        Table table = this.base.getTable("TableTest2");
        assertThat(table, is(notNullValue()));
        assertThat(table.getIdTable(), equalTo("TableTest2"));
        assertThat(table.getSchema().getColonnes(), equalTo(TestBase.listColonnes2));
        assertThat(table.getSchema().getColonnes(), hasSize(TestBase.listColonnes2.size()));
    }

    @Test(expected=TableDejaExistanteException.class)
    public void testTableDejaExistanteException() {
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

    @Test
    public void testBaseGetTables() {
        assertThat(this.base.getTables(), hasSize(1));
        assertThat(this.base.getTables(), containsInAnyOrder(this.base.getTable("TableTest")));

        this.base.creerTable(
            "TableTest2",
            new Schema(TestBase.listColonnes2)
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
            new Schema(TestBase.listColonnes2)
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
        base2.creerTable("TableTest", new Schema(TestBase.listColonnes2));

        base2.inserer("TableTest", Arrays.asList("ColonneTest3", "ColonneTest4"), valeurs1);
        base2.inserer("TableTest", Arrays.asList("ColonneTest4", "ColonneTest3"), valeurs2);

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
        this.base.inserer(
            "TableInexistante",
            Arrays.asList("ColonneTest3", "ColonneTest4"),
            Arrays.asList(
                new Valeur(TypeColonne.INT, 1),
                new Valeur(TypeColonne.VARCHAR, "Test")
            )
        );
    }

    @Test
    public void testBaseFiltrer() {
        for (int i = 1; i <= 5; i++) {
            this.base.inserer(
                "TableTest",
                Arrays.asList("ColonneTest2"),
                Arrays.asList(
                    new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i))
                )
            );
        }

        Schema schema = this.base.getTable("TableTest").getSchema();
        List<Ligne> lignesFiltrees = base.filtrer(
            this.base.getTable("TableTest").getLignes(),
            schema,
            new ConditionComparaison(
                new OperandeColonne("ColonneTest2"),
                OperateurComparaison.SUPERIEUR,
                new OperandeValeur(new Valeur(TypeColonne.VARCHAR, "Test 3"))
            )
        );
        assertThat(lignesFiltrees, hasSize(2));

        List<Ligne> lignesFiltrees2 = base.filtrer(
            this.base.getTable("TableTest").getLignes(),
            schema,
            new ConditionComparaison(
                new OperandeColonne("ColonneTest2"),
                OperateurComparaison.INFERIEUR,
                new OperandeValeur(new Valeur(TypeColonne.VARCHAR, "Test 5"))
            )
        );
        assertThat(lignesFiltrees2, hasSize(4));

        List<Ligne> lignesFiltrees3 = base.filtrer(
            lignesFiltrees2,
            schema,
            new ConditionComparaison(
                new OperandeColonne("ColonneTest2"),
                OperateurComparaison.EGAL,
                new OperandeValeur(new Valeur(TypeColonne.VARCHAR, "Test 2"))
            )
        );
        assertThat(lignesFiltrees3, hasSize(1));
    }

    @Test
    public void testBaseProjeter() {
        for (int i = 0; i <= 2; i++) {
            this.base.inserer(
                "TableTest",
                Arrays.asList("ColonneTest2"),
                Arrays.asList(
                    new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i))
                )
            );
        }

        Schema schema = this.base.getTable("TableTest").getSchema();
        List<Ligne> lignesProjetees = base.projeter(
            this.base.getTable("TableTest").getLignes(),
            schema,
            Arrays.asList("ColonneTest2")
        );

        assertThat(lignesProjetees, hasSize(3));
        for (Ligne ligne : lignesProjetees) {
            assertThat(ligne.getValeurs(), hasSize(1));
            assertThat(ligne.getValeur(0).getType(), equalTo(TypeColonne.VARCHAR));
        }

        lignesProjetees = base.projeter(
            this.base.getTable("TableTest").getLignes(),
            schema,
            Arrays.asList("ColonneTest", "ColonneTest2")
        );
        
        assertThat(lignesProjetees, hasSize(3));
        for (Ligne ligne : lignesProjetees) {
            assertThat(ligne.getValeurs(), hasSize(2));
            assertThat(ligne.getValeur(0).getType(), equalTo(TypeColonne.SERIAL));
            assertThat(ligne.getValeur(1).getType(), equalTo(TypeColonne.VARCHAR));
        }

        lignesProjetees = base.projeter(
            this.base.getTable("TableTest").getLignes(),
            schema,
            Arrays.asList("ColonneTest2", "ColonneTest")
        );
        
        assertThat(lignesProjetees, hasSize(3));
        for (Ligne ligne : lignesProjetees) {
            assertThat(ligne.getValeurs(), hasSize(2));
            assertThat(ligne.getValeur(0).getType(), equalTo(TypeColonne.VARCHAR));
            assertThat(ligne.getValeur(1).getType(), equalTo(TypeColonne.SERIAL));
        }
    }

    @Test
    public void testBaseSupprimer() {
        for (int i = 1; i <= 5; i++) {
            this.base.inserer(
                "TableTest",
                Arrays.asList("ColonneTest2"),
                Arrays.asList(
                    new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i))
                )
            );
        }

        Schema schema = this.base.getTable("TableTest").getSchema();
        this.base.supprimer(
            "TableTest",
            new ConditionComparaison(
                new OperandeColonne("ColonneTest2"),
                OperateurComparaison.SUPERIEUR,
                new OperandeValeur(new Valeur(TypeColonne.VARCHAR, "Test 3"))
            )
        );

        List<Ligne> lignesRestantes = this.base.getTable("TableTest").getLignes();
        assertThat(lignesRestantes, hasSize(3));
        for (Ligne ligne : lignesRestantes) {
            Valeur valeur = ligne.getValeur(schema.getIndexColonne("ColonneTest2"));
            assertThat(valeur.getType(), equalTo(TypeColonne.VARCHAR));
            assertThat(valeur.getValeur(), anyOf(equalTo("Test 1"), equalTo("Test 2"), equalTo("Test 3")));
        }
    }
}