package pi_doo.sgbd.modele;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

//TODO Add TestTable.class,
@RunWith(Suite.class)
@Suite.SuiteClasses({
    TestBase.class,
    TestSchema.class,
    TestColonne.class,
    TestLigne.class,
    TestValeur.class,
})

public class AllTestsModele {}