package pi_doo.sgbd.modele;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;

import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import pi_doo.sgbd.exception.IndexHorsLimitesException;

public class TestLigne {

    private Ligne ligne;
    private Valeur v1;
    private Valeur v2;

    @Before
    public void avantTest() {
        v1 = new Valeur(TypeColonne.INT, 42);
        v2 = new Valeur(TypeColonne.VARCHAR, "Test");
        List<Valeur> valeurs = Arrays.asList(v1, v2);
        this.ligne = new Ligne(valeurs);
    }

    @Test
    public void testgetValeurs() {
        assertThat(ligne.getValeurs(), is(notNullValue()));
        assertThat(ligne.getValeurs(), hasSize(2));
    }

    @Test
    public void testgetValeurIndex() {
        assertThat(ligne.getValeur(0), is(equalTo(v1)));
        assertThat(ligne.getValeur(1), is(equalTo(v2)));
        assertThat(ligne.getValeur(0).getInt(), is(equalTo(42)));
        assertThat(ligne.getValeur(1).getString(), is(equalTo("Test")));
    }

    @Test(expected = IndexHorsLimitesException.class)
    public void testgetValeurIndexTropHaut() {
        ligne.getValeur(2);
}

    @Test(expected = IndexHorsLimitesException.class)
        public void testgetValeurIndexNegatif() {
            ligne.getValeur(-1);
}
}