package pi_doo.sgbd.requete;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

//TestFiltrage.class,
//TestProduitCartesien.class,
@RunWith(Suite.class)
@Suite.SuiteClasses({
    TestSelection.class,
    TestProjection.class,
})

public class AllTestsRequete {}