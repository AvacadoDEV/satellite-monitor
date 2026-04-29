package com.spaceorg.satellite;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import org.junit.Test;

public class BatteryMonitorTest {
    @Test
    public void testBatteryLevels() {
        BatteryMonitor monitor = new BatteryMonitor();
        // Test 1: Should be TRUE
        assertTrue(monitor.isSafe(75.0)); 
        // Test 2: Should be FALSE (below 20)
        assertFalse(monitor.isSafe(15.0)); 
        // Test 3: Should be FALSE (above 100)
        assertFalse(monitor.isSafe(105.0)); 
    }
}
