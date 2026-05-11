package pi_doo.sgbd;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import pi_doo.sgbd.AllTestsSGBD;
import pi_doo.condition.AllTestsCondition;

@RunWith(Suite.class)
@SuiteClasses({
    AllTestsSGBD.class,
    AllTestsCondition.class,
})

public class AllTestsSGBD{}