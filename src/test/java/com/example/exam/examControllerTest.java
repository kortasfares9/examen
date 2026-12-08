package com.example.exam;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import org.junit.jupiter.api.Test;

class examControllerTest {

    private final examController controller = new examController();

    @Test
    void homeReturnsStatusUp() {
        Map<String, String> body = controller.home();
        assertEquals("tip-api", body.get("service"));
        assertEquals("up", body.get("status"));
    }

    @Test
    void tipReturnsKnownTip() {
        Map<String, String> body = controller.tip();
        assertTrue(examController.TIPS.contains(body.get("tip")));
    }
}
