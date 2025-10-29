package com.designpatterns.proxy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProxyTest {
    @Test
    void testProxyCaching() {
        SongService proxy = new SongServiceProxy();
        Song first = proxy.searchById(1);
        Song second = proxy.searchById(1);
        assertSame(first, second, "Proxy should return cached song");
    }
}
