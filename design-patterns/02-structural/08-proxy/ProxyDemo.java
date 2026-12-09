/**
 * PROXY PATTERN
 * -------------
 * A stand-in that implements the same interface as the real object and controls
 * access to it — to add laziness, caching, security or logging transparently.
 * e.g. a caching proxy over an expensive image loader.
 *
 * The pain (without it):
 *   You bolt caching/logging INTO the real class, mixing concerns, or you repeat
 *   that boilerplate at every call site.
 *
 * The fix:
 *   A proxy wraps the real subject, same interface, and adds the cross-cutting
 *   concern (here: cache + lazy load) before/after delegating.
 *
 * TIP TO REMEMBER:
 *   "A bodyguard/receptionist for the real object." Same face to callers, but it
 *   decides IF/WHEN the real work happens. Spring @Transactional & AOP are proxies.
 */

import java.util.HashMap;
import java.util.Map;

public class ProxyDemo {

    // The shared interface
    interface ImageLoader { String load(String path); }

    // ---------- the REAL subject: expensive ----------
    static class RealImageLoader implements ImageLoader {
        public String load(String path) {
            System.out.println("  (expensive disk read for " + path + ")");
            return "<pixels of " + path + ">";
        }
    }

    // ---------- THE FIX: a caching proxy, same interface ----------
    static class CachingImageLoader implements ImageLoader {
        private final ImageLoader real = new RealImageLoader();
        private final Map<String, String> cache = new HashMap<>();

        public String load(String path) {
            // control access: only hit the real loader on a cache miss
            return cache.computeIfAbsent(path, real::load);
        }
    }

    public static void main(String[] args) {
        ImageLoader loader = new CachingImageLoader();
        loader.load("logo.png");   // miss -> expensive read
        loader.load("logo.png");   // hit  -> no read, served from cache
        System.out.println("\nExpected -> expensive read prints ONCE; second call is cached");
    }
}

