package junitPrograms;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    TestHomePage.class,
    TestUploadPage.class
})
public class SuiteClass {
}
