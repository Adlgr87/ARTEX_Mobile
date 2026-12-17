package com.honer.artexmobile;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class PrivCompatTest {

    @Test
    public void localCommandReturnsExitCode() {
        Priv.Res result = Priv.INSTANCE.local("exit 7", 2);
        assertEquals(7, result.getCode());
    }

    @Test
    public void localCommandHonorsTimeoutOnAllSupportedApis() {
        long started = System.currentTimeMillis();
        Priv.Res result = Priv.INSTANCE.local("sleep 5", 1);
        long elapsed = System.currentTimeMillis() - started;
        assertEquals(-124, result.getCode());
        assertTrue("el timeout tardó demasiado: " + elapsed + " ms", elapsed < 4000L);
    }
}
