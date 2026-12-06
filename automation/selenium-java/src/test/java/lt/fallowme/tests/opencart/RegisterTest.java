
package lt.fallowme.tests.opencart;

import org.junit.jupiter.api.Test;

public class RegisterTest extends OpenCartTestBase {

    @Test
    void userCanRegister() {
        assertAccountCreated(registerAccount(uniqueEmail()));
    }
}
