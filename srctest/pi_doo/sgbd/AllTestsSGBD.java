package pi_doo.sgbd;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import pi_doo.sgbd.modele.AllTestsModele;
import pi_doo.sgbd.condition.AllTestsCondition;

//TODO Add AllTestsCondition.class,
@RunWith(Suite.class)
@SuiteClasses({
    AllTestsModele.class,
})

public class AllTestsSGBD{}