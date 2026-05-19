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
import java.util.LinkedHashSet;

import pi_doo.sgbd.condition.ConditionComparaison;
import pi_doo.sgbd.condition.OperateurComparaison;
import pi_doo.sgbd.condition.OperandeColonne;
import pi_doo.sgbd.condition.OperandeValeur;
import pi_doo.sgbd.exception.NombreValeursInvalideException;
import pi_doo.sgbd.exception.ColonneInexistanteException;
import pi_doo.sgbd.exception.LigneException;

public class TestTable {
    private static LinkedHashSet<Colonne> setColonnes;
    private static List<String> listColonnesString;
    private static LinkedHashSet<Colonne> setColonnes2;
    private static List<String> listColonnes2String;
    private static List<Valeur> listValeurs;
    private static List<Valeur> listValeurs2;
    private static Schema schema;
    private Table table;

    @BeforeClass
    public static void beforeClass() {
        TestTable.setColonnes = new LinkedHashSet<>(Arrays.asList(
                new Colonne("ColonneTest", TypeColonne.INT),
                new Colonne("ColonneTest2", TypeColonne.VARCHAR)
        ));

        TestTable.listColonnesString = Collections.unmodifiableList(Arrays.asList(
                "ColonneTest",
                "ColonneTest2"
        ));

        TestTable.listValeurs = Collections.unmodifiableList(Arrays.asList(
                new Valeur(TypeColonne.INT, 42),
                new Valeur(TypeColonne.VARCHAR, "Test")
        ));

        TestTable.setColonnes2 = new LinkedHashSet<>(Arrays.asList(
                new Colonne("ColonneTest3", TypeColonne.INT),
                new Colonne("ColonneTest4", TypeColonne.VARCHAR),
                new Colonne("Serial1", TypeColonne.SERIAL),
                new Colonne("Serial2", TypeColonne.SERIAL),
                new Colonne("ColonneTest5", TypeColonne.VARCHAR)
        ));

        TestTable.listColonnes2String = Collections.unmodifiableList(Arrays.asList(
                "ColonneTest3",
                "ColonneTest4",
                "ColonneTest5"
        ));

        TestTable.listValeurs2 = Collections.unmodifiableList(Arrays.asList(
                new Valeur(TypeColonne.INT, 42),
                new Valeur(TypeColonne.VARCHAR, "Test2"),
                new Valeur(TypeColonne.VARCHAR, "Test3")
        ));

        TestTable.schema = new Schema(TestTable.setColonnes);
    }

    @Before
    public void beforeTest() {
        this.table = new Table("TableTest", TestTable.schema);
    }

    @Test
    public void testTableGetIdTable() {
        assertThat(this.table.getIdTable(), equalTo("TableTest"));
    }

    @Test
    public void testTableGetSchema() {
        assertThat(this.table.getSchema(), equalTo(TestTable.schema));
    }

    @Test
    public void testTableInserer() {
        this.table.insererLigne(
            TestTable.listColonnesString,
            TestTable.listValeurs
        );
        assertThat(this.table.getLignes(), hasSize(1));
        Ligne ligne1 = this.table.getLignes().get(0);
        assertThat(ligne1.getValeur(this.table.getSchema().getIndexColonne("ColonneTest")).getInt(), equalTo(42));
        assertThat(ligne1.getValeur(this.table.getSchema().getIndexColonne("ColonneTest2")).getString(), equalTo("Test"));

        Table table2 = new Table("TableTest2", new Schema(TestTable.setColonnes2));
        table2.insererLigne(
            TestTable.listColonnes2String,
            TestTable.listValeurs2
        );
        assertThat(table2.getLignes(), hasSize(1));
        Ligne ligne2 = table2.getLignes().get(0);
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("ColonneTest3")).getInt(), equalTo(42));
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("Serial1")).getInt(), equalTo(1));
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("Serial2")).getInt(), equalTo(2));
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("ColonneTest4")).getString(), equalTo("Test2"));
        assertThat(ligne2.getValeur(table2.getSchema().getIndexColonne("ColonneTest5")).getString(), equalTo("Test3"));
    }

    @Test(expected=NombreValeursInvalideException.class)
    public void testTableInsererException() {
        this.table.insererLigne(
            TestTable.listColonnesString,
            TestTable.listValeurs2
        );
    }

    @Test(expected=ColonneInexistanteException.class)
    public void testTableInsererException2() {
        this.table.insererLigne(
            TestTable.listColonnes2String,
            TestTable.listValeurs2
        );
    }

    @Test(expected=LigneException.class)
    public void testTableInsererException3() {
        this.table.insererLigne(
            TestTable.listColonnesString,
            Arrays.asList(
                new Valeur(TypeColonne.VARCHAR, "ERREUR"),
                new Valeur(TypeColonne.VARCHAR, "Test2")
            )
        );
    }

    @Test(expected=LigneException.class)
    public void testTableInsererException4() {
        this.table.insererLigne(
            TestTable.listColonnesString,
            Arrays.asList(
                new Valeur(TypeColonne.SERIAL, 45),
                new Valeur(TypeColonne.VARCHAR, "Test2")
            )
        );
    }

    @Test
    public void testTableGetLignes() {
        assertThat(this.table.getLignes(), hasSize(0));
        this.table.insererLigne(TestTable.listColonnesString, TestTable.listValeurs);
        assertThat(this.table.getLignes(), hasSize(1));
        Ligne ligne = this.table.getLignes().get(0);
        assertThat(ligne.getValeurs(), equalTo(TestTable.listValeurs));
    }

    @Test
    public void testTableSupprimer() {
        this.table.insererLigne(TestTable.listColonnesString, TestTable.listValeurs);
        this.table.insererLigne(TestTable.listColonnesString, Arrays.asList(
            new Valeur(TypeColonne.INT, 43),
            new Valeur(TypeColonne.VARCHAR, "Test2")
        ));
        
        assertThat(this.table.getLignes(), hasSize(2));
        int nb = this.table.supprimerLignes(new ConditionComparaison(
            new OperandeColonne("ColonneTest"),
            OperateurComparaison.EGAL,
            new OperandeValeur(new Valeur(TypeColonne.INT, 42))
        ));
        assertThat(this.table.getLignes(), hasSize(1));
        assertThat(nb, equalTo(1));

        nb = this.table.supprimerLignes(new ConditionComparaison(
            new OperandeColonne("ColonneTest"),
            OperateurComparaison.SUPERIEUR,
            new OperandeValeur(new Valeur(TypeColonne.INT, 100))
        ));
        assertThat(this.table.getLignes(), hasSize(1));
        assertThat(nb, equalTo(0));
    }
}