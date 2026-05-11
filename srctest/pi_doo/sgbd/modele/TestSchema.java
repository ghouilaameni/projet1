package pi_doo.sgbd.modele;

import org.junit.Test;
import org.junit.BeforeClass;
import org.junit.Before;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.hasSize;

import static org.hamcrest.MatcherAssert.assertThat;

import java.util.Arrays;
import java.util.List;

public class TestSchema {
    private static List<Colonne> listColonnes;
    private Schema schema;

    @BeforeClass
    public static void beforeClass() {
        TestSchema.listColonnes = Collections.unmodifiableList(Arrays.asList(
                new Colonne("ColonneTest", TypeColonne.SERIAL),
                new Colonne("ColonneTest2", TypeColonne.VARCHAR)
        ));
    }

    @Before
    public void beforeTest() {
        TestSchema.schema = new Schema(TestSchema.listColonnes);
    }

    @Test
    public void testSchemaContientColonne() {
        assertThat(TestSchema.schema.contientColonne("ColonneTest"), is(true));
        assertThat(TestSchema.schema.contientColonne("ColonneTest2"), is(true));
        assertThat(TestSchema.schema.contientColonne("ColonneInexistante"), is(false));
    }

    @Test
    public void testSchemaGetIndexColonne() {
        assertThat(TestSchema.schema.getIndexColonne("ColonneTest"), is(0));
        assertThat(TestSchema.schema.getIndexColonne("ColonneTest2"), is(1));
    }

    @Test(expected=ColonneInexistanteException.class)
    public void testSchemaColonneInexistanteException() {
        TestSchema.schema.getIndexColonne("ColonneInexistante");
    }

    @Test
    public void testSchemaGetColonne() {
        assertThat(TestSchema.schema.getColonne("ColonneTest"), equalTo(TestSchema.listColonnes.get(0)));
        assertThat(TestSchema.schema.getColonne("ColonneTest2"), equalTo(TestSchema.listColonnes.get(1)));
    }

    @Test(expected=ColonneInexistanteException.class)
    public void testSchemaGetColonneInexistante() {
        TestSchema.schema.getColonne("ColonneInexistante");
    }

    @Test
    public void testSchemaGetColonnes() {
        assertThat(TestSchema.schema.getColonnes(), equalTo(TestSchema.listColonnes));
        assertThat(TestSchema.schema.getColonnes(), hasSize(TestSchema.listColonnes.size()));
    }

    @Test
    public void testSchemaValeurValide() {
        assertThat(TestSchema.schema.valeurValide("ColonneTest", new Valeur(TypeColonne.SERIAL, 1)), is(true));
        assertThat(TestSchema.schema.valeurValide("ColonneTest2", new Valeur(TypeColonne.VARCHAR, "Test")), is(true));
        assertThat(TestSchema.schema.valeurValide("ColonneTest", new Valeur(TypeColonne.VARCHAR, "Test")), is(false));
        assertThat(TestSchema.schema.valeurValide("ColonneTest2", new Valeur(TypeColonne.SERIAL, 1)), is(false));
    }
}