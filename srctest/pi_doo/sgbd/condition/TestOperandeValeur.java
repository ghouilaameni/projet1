package pi_doo.sgbd.condition;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.TypeColonne;
import pi_doo.sgbd.modele.Valeur;

public class TestOperandeValeur {

    private Valeur vInt;
    private Valeur vString;
    private OperandeValeur opValeurInt;
    private OperandeValeur opValeurString;

    @Before
    public void setUp() {
        vInt = new Valeur(TypeColonne.INT, 67);
        vString = new Valeur(TypeColonne.VARCHAR, "Test");
        opValeurInt = new OperandeValeur(vInt);
        opValeurString = new OperandeValeur(vString);
    }

    @Test
    public void testEvaluer() {
        Ligne ligneQuelconque = new Ligne(new ArrayList<>());
        Schema schemaQuelconque = new Schema(new ArrayList<>());

        assertThat(opValeurInt.evaluer(ligneQuelconque, schemaQuelconque), is(equalTo(vInt)));
        assertThat(opValeurString.evaluer(ligneQuelconque, schemaQuelconque), is(equalTo(vString)));
    }

    @Test
    public void testContenuValeur() {
        Ligne ligne = null;
        Schema schema = null;

        assertThat(opValeurInt.evaluer(ligne, schema).getInt(), is(equalTo(67)));
        assertThat(opValeurString.evaluer(ligne, schema).getString(), is(equalTo("Test")));
    }
}