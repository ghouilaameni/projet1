package pi_doo.sgbd;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import pi_doo.sgbd.modele.AllTestsModele;
import pi_doo.sgbd.condition.AllTestsCondition;
import pi_doo.sgbd.requete.AllTestsRequete;

@RunWith(Suite.class)
@SuiteClasses({
    AllTestsModele.class,
    AllTestsCondition.class,
    AllTestsRequete.class,
})

public class AllTestsSGBD{}