package pi_doo.sgbd.modele;

import static org.hamcrest.CoreMatchers.assertEquals;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class TestValeur{

    private Valeur valeurInt;
    private Valeur valeurVarchar;
    
    @BeforeClass
    public void beforeClass(){
        this.valeurInt = new Valeur(TypeColonne.INT, 10);
    }

    @Test
    public void testgetValeur(){
        assertEquals(10, valeurInt.getValeur());
    }

    @Test
    public void testgetType(){
        assertEquals(TypeColonne.INT, valeurInt.getType());
    }

    @Test
    public void testgetInt(){
        assertEquals(10, valeurInt.getInt());
    }

    @Before
    public void beforeTest(){
        this.valeurVarchar = new Valeur(TypeColonne.VARCHAR, "cacahuète");
    }

    @Test
    public void testgetString(){
        assertThat(valeurVarchar, equalTo("cacahuète"));
    }
}
