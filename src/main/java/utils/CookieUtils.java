package utils;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.net.URLDecoder;
import java.net.URLEncoder;

public class CookieUtils {

    public static Cookie getCookie(HttpServletRequest request, String name) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(name)) {
                    return cookie;
                }
            }
        }
        return null;
    }

    public static String getValue(HttpServletRequest request, String name, String defaultValue) {
        try {
            Cookie cookie = getCookie(request, name);
            return cookie != null ? URLDecoder.decode(cookie.getValue(), "UTF-8") : defaultValue;
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public static String getValue(HttpServletRequest request, String name) {
        return getValue(request, name, "");
    }

    public static Cookie add(String name, String value, int hours, HttpServletResponse response) {
        try {
            String safeValue = URLEncoder.encode(value, "UTF-8");
            Cookie cookie = new Cookie(name, safeValue);
            cookie.setMaxAge(hours * 60 * 60);
            cookie.setPath("/");
            response.addCookie(cookie);
            return cookie;
        } catch (Exception e) {
            return null;
        }
    }

    public static void remove(String name, HttpServletResponse response) {
        Cookie cookie = new Cookie(name, "");
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);
    }
}