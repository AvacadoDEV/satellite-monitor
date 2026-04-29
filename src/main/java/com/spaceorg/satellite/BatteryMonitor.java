package com.spaceorg.satellite;

public class BatteryMonitor {
    public boolean isSafe(double level) {
        // Safe range is 20% to 100%
        return level >= 20.0 && level <= 100.0;
    }
}
