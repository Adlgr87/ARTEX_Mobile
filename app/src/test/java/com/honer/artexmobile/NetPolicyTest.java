package com.honer.artexmobile;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class NetPolicyTest {

    @Test
    public void normalizeUsesHttpsForPublicHosts() {
        assertEquals("https://api.openai.com/v1", Net.INSTANCE.normalize("api.openai.com/v1"));
        assertEquals("https://example.com", Net.INSTANCE.normalize("example.com"));
    }

    @Test
    public void normalizeKeepsHttpForPrivateLanTargets() {
        assertEquals("http://192.168.1.50:8787", Net.INSTANCE.normalize("192.168.1.50:8787"));
        assertEquals("http://127.0.0.1:11434/v1", Net.INSTANCE.normalize("127.0.0.1:11434/v1"));
        assertEquals("http://ollama.local:11434/v1", Net.INSTANCE.normalize("ollama.local:11434/v1"));
    }

    @Test
    public void normalizeDoesNotDowngradeExplicitHttps() {
        assertEquals("https://192.168.1.50:8787", Net.INSTANCE.normalize("https://192.168.1.50:8787"));
    }

    @Test
    public void hostOfHandlesPortsCredentialsAndIpv6() {
        assertEquals("api.openai.com", Net.hostOf("https://api.openai.com/v1"));
        assertEquals("example.com", Net.hostOf("http://user:pass@example.com:8080/x"));
        assertEquals("[::1]", Net.hostOf("http://[::1]:8787/x"));
    }

    @Test
    public void privateHostClassificationDoesNotAcceptPublicAddresses() {
        assertTrue(Net.isPrivateHost("10.0.0.8"));
        assertTrue(Net.isPrivateHost("172.16.0.8"));
        assertTrue(Net.isPrivateHost("192.168.1.8"));
        assertTrue(Net.isPrivateHost("127.0.0.1"));
        assertTrue(Net.isPrivateHost("fd00::1"));
        assertFalse(Net.isPrivateHost("8.8.8.8"));
        assertFalse(Net.isPrivateHost("1.1.1.1"));
        assertFalse(Net.isPrivateHost("172.32.0.8"));
        assertFalse(Net.isPrivateHost("2606:4700:4700::1111"));
    }
}
