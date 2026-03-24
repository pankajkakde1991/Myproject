package hooks;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseTest {

    @Before
    public void setup() throws Exception {
        init();
    }

    @After
    public void tearDownScenario() {
        tearDown();
    }
}
