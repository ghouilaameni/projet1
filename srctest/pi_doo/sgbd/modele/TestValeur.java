package pi_doo.sgbd.modele;

import static org.hamcrest.CoreMatchers.*;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class TestValeur{

    private Valeur valeurInt;
    private Valeur valeurVarchar;
    
    @Before
    public void avantTest(){
        this.valeurInt = new Valeur(TypeColonne.INT, 10);
        this.valeurVarchar = new Valeur(TypeColonne.VARCHAR, "cacahuète");
    }

    @Test
    public void verifieValeur(){
        assertEquals(10, valeurInt.getValeur());
    }

    @Test
    public void verifieType(){
        assertEquals(TypeColonne.INT, valeurInt.getType());
    }

    @Test
    public void verifieInt(){
        assertEquals(10, valeurInt.getInt());
    }

    @Test
    public void verifieString(){
        assertThat(valeurVarchar, equalTo("cacahuète"));
    }
}
