package pi_doo.sgbd.condition;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.Test;
import org.junit.Ignore;

import java.util.Arrays;
import java.util.LinkedHashSet;

import pi_doo.sgbd.modele.TypeColonne;
import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.Colonne;

public class TestOperandeColonne {
    @Test
    public void testOperandeColonneEvaluer() {
        Valeur alice = new Valeur(TypeColonne.VARCHAR, "Alice");
        Valeur unInt = new Valeur(TypeColonne.INT, 1);
        Schema schema = new Schema(new LinkedHashSet<>(Arrays.asList(
            new Colonne("id", TypeColonne.INT),
            new Colonne("name", TypeColonne.VARCHAR)
        )));
        Ligne ligne = new Ligne(Arrays.asList(unInt, alice));

        OperandeColonne opColonne = new OperandeColonne("name");
        assertThat(opColonne.evaluer(ligne, schema), equalTo(alice));
        OperandeColonne opColonneId = new OperandeColonne("id");
        assertThat(opColonneId.evaluer(ligne, schema), equalTo(unInt));
    }
}