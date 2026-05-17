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
import pi_doo.sgbd.exception.SelectionException;

public class TestProjection {
    private static Table table;

    @BeforeClass
    public static void beforeTest() {
        TestProjection.table = new Table(
            "TableTest",
            new Schema(
                new LinkedHashSet<>(Arrays.asList(
                    new Colonne("ColonneTest", TypeColonne.SERIAL),
                    new Colonne("ColonneTest2", TypeColonne.VARCHAR),
                    new Colonne("ColonneTest3", TypeColonne.INT)
                ))
            )
        );

        for (int i = 0; i <= 2; i++) {
            TestProjection.table.insererLigne(
                Arrays.asList("ColonneTest2", "ColonneTest3"),
                Arrays.asList(
                    new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i)),
                    new Valeur(TypeColonne.INT, i)
                )
            );
        }
    }

    @Test
    public void testProjection() {
        Table resultat = Projection.projeter(TestProjection.table, Arrays.asList("ColonneTest2", "ColonneTest3"));

        assertThat(resultat.getSchema().getColonnes(), hasSize(2));
        assertThat(resultat.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("ColonneTest2")),
            hasProperty("idColonne", equalTo("ColonneTest3"))
        ));
        assertThat(resultat.getLignes(), hasSize(3));

        for (int i = 0; i <= 2; i++) {
            Ligne ligne = resultat.getLignes().get(i);
            assertThat(ligne.getValeur(0), equalTo(new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i))));
            assertThat(ligne.getValeur(1), equalTo(new Valeur(TypeColonne.INT, i)));
        }
    }

    @Test
    public void testProjectionOrdreAutre() {
        Table resultat = Projection.projeter(TestProjection.table, Arrays.asList("ColonneTest3", "ColonneTest2", "ColonneTest"));

        assertThat(resultat.getSchema().getColonnes(), hasSize(3));
        assertThat(resultat.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("ColonneTest3")),
            hasProperty("idColonne", equalTo("ColonneTest2")),
            hasProperty("idColonne", equalTo("ColonneTest"))
        ));
        assertThat(resultat.getLignes(), hasSize(3));

        for (int i = 0; i <= 2; i++) {
            Ligne ligne = resultat.getLignes().get(i);
            assertThat(ligne.getValeur(0), equalTo(new Valeur(TypeColonne.INT, i)));
            assertThat(ligne.getValeur(1), equalTo(new Valeur(TypeColonne.VARCHAR, String.format("Test %d", i))));
            assertThat(ligne.getValeur(2), equalTo(TestProjection.table.getLignes().get(i).getValeur(0)));
        }
    }

    @Test
    public void testProjectionTableVide(){
        Table tableVide = new Table(
            "TableVide",
            new Schema(
                new LinkedHashSet<>(Arrays.asList(
                    new Colonne("ColonneTest", TypeColonne.SERIAL),
                    new Colonne("ColonneTest2", TypeColonne.VARCHAR),
                    new Colonne("ColonneTest3", TypeColonne.INT)
                ))
            )
        );

        Table resultat = Projection.projeter(tableVide, Arrays.asList("ColonneTest2", "ColonneTest3"));

        assertThat(resultat.getSchema().getColonnes(), hasSize(2));
        assertThat(resultat.getSchema().getColonnes(), contains(
            hasProperty("idColonne", equalTo("ColonneTest2")),
            hasProperty("idColonne", equalTo("ColonneTest3"))
        ));
        assertThat(resultat.getLignes(), hasSize(0));
    }

    @Test(expected=SelectionException.class)
    public void testProjectionColonneInexistante() {
        Projection.projeter(TestProjection.table, Arrays.asList("ColonneInexistante"));
    }

    @Test(expected=SelectionException.class)
    public void testProjectionColonneExistanteEtInexistante() {
        Projection.projeter(TestProjection.table, Arrays.asList("ColonneTest2", "ColonneInexistante"));
    }
}