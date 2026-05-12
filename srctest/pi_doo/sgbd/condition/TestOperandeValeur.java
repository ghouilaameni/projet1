package pi_doo.sgbd.condition;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.Test;

import pi_doo.sgbd.modele.TypeColonne;
import pi_doo.sgbd.modele.Valeur;

public class TestOperandeValeur {
    @Test
    public void testOperandeValeurEvaluer() {
        Valeur vInt = new Valeur(TypeColonne.INT, 42);
        Valeur vString = new Valeur(TypeColonne.VARCHAR, "Test");
        OperandeValeur opValeurInt = new OperandeValeur(vInt);
        OperandeValeur opValeurString = new OperandeValeur(vString);
        assertThat(opValeurInt.evaluer(null, null), equalTo(vInt));
        assertThat(opValeurString.evaluer(null, null), equalTo(vString));
    }
}