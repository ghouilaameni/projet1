package pi_doo.sgbd.modele;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.BeforeClass;
import org.junit.Test;

import pi_doo.sgbd.exception.TypeIncompatibleException;

public class TestValeur {

    private static Valeur valeurInt;
    private static Valeur valeurVarchar;
    
    @BeforeClass
    public static void avantTest() {
        TestValeur.valeurInt = new Valeur(TypeColonne.INT, 10);
        TestValeur.valeurVarchar = new Valeur(TypeColonne.VARCHAR, "cacahuete");
    }

    @Test(expected=TypeIncompatibleException.class)
    public void testValeurException() {
        new Valeur(TypeColonne.INT, "Test");
    }

    @Test(expected=TypeIncompatibleException.class)
    public void testValeurException2() {
        new Valeur(TypeColonne.SERIAL, false);
    }

    @Test(expected=TypeIncompatibleException.class)
    public void testValeurException3() {
        new Valeur(TypeColonne.VARCHAR, 42);
    }

    @Test
    public void testgetValeur() {
        assertThat(TestValeur.valeurInt.getValeur(), equalTo(10));
    }

    @Test
    public void testgetTypeColonne() {
        assertThat(TestValeur.valeurInt.getType(), equalTo(TypeColonne.INT));
        assertThat(TestValeur.valeurVarchar.getType(), equalTo(TypeColonne.VARCHAR));
    }

    @Test
    public void testgetInt() {
        assertThat(TestValeur.valeurInt.getInt(), equalTo(10));
    }

    @Test(expected=TypeIncompatibleException.class)
    public void testgetIntIncompatible() {
        TestValeur.valeurVarchar.getInt();
    }

    @Test
    public void testgetString() {
        assertThat(TestValeur.valeurVarchar.getString(), equalTo("cacahuete"));
    }

    @Test(expected=TypeIncompatibleException.class)
    public void testgetStringIncompatible() {
        TestValeur.valeurInt.getString();
    }
}