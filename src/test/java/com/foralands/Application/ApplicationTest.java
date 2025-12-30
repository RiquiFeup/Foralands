package com.foralands.Application;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ApplicationTest {
    @Test
    public void testApplicationInstantiation() {
        Application app = new Application();
        assertNotNull(app);
    }

}
