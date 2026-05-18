package cn.edu.video.utils;

import org.bouncycastle.crypto.digests.SM3Digest;
import org.bouncycastle.util.encoders.Hex;

public class GMUtils {

    public static String calcHash(String data) {
        byte[] dataBytes = data.getBytes();
        SM3Digest digest = new SM3Digest();
        digest.update(dataBytes, 0, dataBytes.length);
        byte[] hash = new byte[digest.getDigestSize()];
        digest.doFinal(hash, 0);
        return new String(Hex.encode(hash)).toLowerCase();
    }
}
