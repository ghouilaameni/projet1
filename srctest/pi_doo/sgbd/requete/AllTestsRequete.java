package pi_doo.sgbd.requete;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

//TestProduitCartesien.class,
@RunWith(Suite.class)
@Suite.SuiteClasses({
    TestSelection.class,
    TestProjection.class,
    TestFiltrage.class,
})

public class AllTestsRequete {}