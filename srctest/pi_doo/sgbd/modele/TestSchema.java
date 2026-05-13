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

import pi_doo.sgbd.exception.ColonneInexistanteException;
import pi_doo.sgbd.exception.ColonneDejaExistanteException;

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
        this.schema = new Schema(TestSchema.listColonnes);
    }

    @Test
    public void testSchemaContientColonne() {
        assertThat(this.schema.contientColonne("ColonneTest"), is(true));
        assertThat(this.schema.contientColonne("ColonneTest2"), is(true));
        assertThat(this.schema.contientColonne("ColonneInexistante"), is(false));
    }

    @Test
    public void testSchemaGetIndexColonne() {
        assertThat(this.schema.getIndexColonne("ColonneTest"), is(0));
        assertThat(this.schema.getIndexColonne("ColonneTest2"), is(1));
    }

    @Test(expected=ColonneInexistanteException.class)
    public void testSchemaColonneInexistanteException() {
        this.schema.getIndexColonne("ColonneInexistante");
    }

    @Test
    public void testSchemaGetColonne() throws ColonneInexistanteException {
        assertThat(this.schema.getColonne("ColonneTest"), equalTo(TestSchema.listColonnes.get(0)));
        assertThat(this.schema.getColonne("ColonneTest2"), equalTo(TestSchema.listColonnes.get(1)));
    }

    @Test(expected=ColonneInexistanteException.class)
    public void testSchemaGetColonneInexistante() throws ColonneInexistanteException {
        this.schema.getColonne("ColonneInexistante");
    }

    @Test
    public void testSchemaGetColonnes() {
        assertThat(this.schema.getColonnes(), equalTo(TestSchema.listColonnes));
        assertThat(this.schema.getColonnes(), hasSize(TestSchema.listColonnes.size()));
    }

    @Test
    public void testSchemaValeurValide() {
        assertThat(this.schema.valeurValide("ColonneTest", new Valeur(TypeColonne.SERIAL, 1)), is(true));
        assertThat(this.schema.valeurValide("ColonneTest2", new Valeur(TypeColonne.VARCHAR, "Test")), is(true));
        assertThat(this.schema.valeurValide("ColonneTest", new Valeur(TypeColonne.VARCHAR, "Test")), is(false));
        assertThat(this.schema.valeurValide("ColonneTest2", new Valeur(TypeColonne.SERIAL, 1)), is(false));
    }

    @Test(expected=ColonneDejaExistanteException.class)
    public void testSchemaValeurValideColonneDejaExistante() {
        new Schema(Arrays.asList(
                new Colonne("ColonneTest", TypeColonne.SERIAL),
                new Colonne("ColonneTest", TypeColonne.VARCHAR)
        ));
    }
}