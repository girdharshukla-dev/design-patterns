package proxy_pattern;

import java.util.HashMap;
import java.util.Map;

interface VideoService {
    String get(String id);
}

class RealVideoService implements VideoService {
    public String get(String id) {
        System.out.println("Downloading " + id);
        return "video-" + id;
    }
}

class CachedVideoService implements VideoService {
    private final VideoService real;
    private final Map<String, String> cache = new HashMap<>();

    CachedVideoService(VideoService real) {
        this.real = real;
    }

    public String get(String id) {
        return cache.computeIfAbsent(id, key -> real.get(key));
    }
}

public class ProxyPattern {
    public static void main(String[] args) {
        VideoService service = new CachedVideoService(new RealVideoService());

        System.out.println(service.get("abc"));
        System.out.println(service.get("abc"));

    }
}