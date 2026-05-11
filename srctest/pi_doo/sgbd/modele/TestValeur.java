package pi_doo.sgbd.modele;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Before;
import org.junit.Test;

public class TestValeur {

    private Valeur valeurInt;
    private Valeur valeurVarchar;
    
    @Before
    public void beforeTest() {
        this.valeurInt = new Valeur(TypeColonne.INT, 10);
        this.valeurVarchar = new Valeur(TypeColonne.VARCHAR, "cacahuète");
    }

    @Test
    public void testgetValeur() {
        assertThat(valeurInt.getValeur(), is(equalTo(10)));
    }

    @Test
    public void testgetType() {
        assertThat(valeurInt.getType(), is(equalTo(TypeColonne.INT)));
        assertThat(valeurVarchar.getType(), is(equalTo(TypeColonne.VARCHAR)));
    }

    @Test
    public void testgetInt() {
        assertThat(valeurInt.getInt(), is(equalTo(10)));
    }

    @Test
    public void testgetString() {
        assertThat(valeurVarchar.getString(), is(equalTo("cacahuète")));
    }
}