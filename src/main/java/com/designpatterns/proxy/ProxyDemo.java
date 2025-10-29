package com.designpatterns.proxy;

public class ProxyDemo {
    public static void run() {
        System.out.println("\n=== Proxy Pattern Demo ===");
        SongService service = new SongServiceProxy();

        System.out.println(service.searchById(1));
        System.out.println(service.searchById(1)); // cached
        System.out.println(service.searchByAlbum("After Hours"));
    }
}
