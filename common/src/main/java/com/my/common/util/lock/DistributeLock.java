package com.my.common.util.lock;

import java.util.HashSet;
import java.util.Set;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class DistributeLock{

    private final Set<String> lockKeys;



    public DistributeLock() {
        this.lockKeys = new HashSet<>();
    }

    public boolean lock(String key) {
        boolean contains = lockKeys.contains(key);
        if (contains) {
            return false;
        }
        lockKeys.add(key);
        return true;
    }

    public void unlock(String key) {
        lockKeys.remove(key);
    }
}
