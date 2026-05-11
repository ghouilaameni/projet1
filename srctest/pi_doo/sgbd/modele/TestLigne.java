package pi_doo.sgbd.modele;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.containsInAnyOrder;

import java.util.Arrays;
import java.util.List;

import org.junit.BeforeClass;
import org.junit.Test;

import pi_doo.sgbd.exception.IndexHorsLimitesException;

public class TestLigne {
    private static Ligne ligne;
    private static Valeur v1;
    private static Valeur v2;

    @BeforeClass
    public static void avantTest() {
        TestLigne.v1 = new Valeur(TypeColonne.INT, 42);
        TestLigne.v2 = new Valeur(TypeColonne.VARCHAR, "Test");
        List<Valeur> valeurs = Arrays.asList(TestLigne.v1, TestLigne.v2);
        TestLigne.ligne = new Ligne(valeurs);
    }

    @Test
    public void testgetValeurs() {
        assertThat(TestLigne.ligne.getValeurs(), containsInAnyOrder(TestLigne.v1, TestLigne.v2));
        assertThat(TestLigne.ligne.getValeurs(), hasSize(2));
    }

    @Test
    public void testgetValeurIndex() {
        assertThat(TestLigne.ligne.getValeur(0), equalTo(TestLigne.v1));
        assertThat(TestLigne.ligne.getValeur(1), equalTo(TestLigne.v2));
        assertThat(TestLigne.ligne.getValeur(0).getInt(), equalTo(42));
        assertThat(TestLigne.ligne.getValeur(1).getString(), equalTo("Test"));
    }

    @Test(expected = IndexHorsLimitesException.class)
    public void testgetValeurIndexTropHaut() {
        TestLigne.ligne.getValeur(1000);
    }

    @Test(expected = IndexHorsLimitesException.class)
    public void testgetValeurIndexNegatif() {
            TestLigne.ligne.getValeur(-1);
    }
}