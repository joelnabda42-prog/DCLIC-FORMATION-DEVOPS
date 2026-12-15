
package com.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void testerAddition() {
        App app = new App();

        int resultat = app.additionner(5, 3);

        assertEquals(8, resultat);
    }
}
