package pi_doo.condition;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    TestConditionComparaison.class,
    TestConditionLogique.class,
    TestOperandeColonne.class,
    TestOperandeValeur.class,
})

public class AllTestsCondition {}