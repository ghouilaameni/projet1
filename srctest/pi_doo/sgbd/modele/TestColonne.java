package pi_doo.sgbd.modele;

import org.junit.Test;
import org.junit.BeforeClass;
import org.junit.Before;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.hasSize;

import static org.hamcrest.MatcherAssert.assertThat;

import java.util.Arrays;
import java.util.Collections;

public class TestColonne {
    private static Colonne colonne;
    private static Colonne colonne2;

    @BeforeClass
    public static void beforeClass() {
        TestColonne.colonne = new Colonne("TestColonne", TypeColonne.INT);
        TestColonne.colonne2 = new Colonne("TestColonne2", TypeColonne.VARCHAR);
    }

    @Test
    public void testColonne(){
        Colonne colonne = new Colonne("TestColonne", TypeColonne.INT);
    }

    @Test
    public void testColonneGetIdColonne(){
        assertThat(TestColonne.colonne.getIdColonne(), equalTo("TestColonne"));
        assertThat(TestColonne.colonne2.getIdColonne(), equalTo("TestColonne2"));
    }

    @Test
    public void testColonneGetTypeColonne(){
        assertThat(TestColonne.colonne.getTypeColonne(), equalTo(TypeColonne.INT));
        assertThat(TestColonne.colonne2.getTypeColonne(), equalTo(TypeColonne.VARCHAR));
    }
}