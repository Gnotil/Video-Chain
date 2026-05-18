package cn.edu.video.utils;

public class UriUtils {

    public static String getQrcode(String host, String code) {
        return String.format("%s?code=%s", host, code);
    }
}
