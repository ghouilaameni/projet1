package pi_doo.sgbd.modele;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    TestBase.class,
    TestTable.class,
    TestSchema.class,
    TestColonne.class,
    TestLigne.class,
    TestValeur.class,
})

public class AllTestsSGBD {}