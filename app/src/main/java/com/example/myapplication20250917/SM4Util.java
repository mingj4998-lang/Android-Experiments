package com.example.myapplication20250917;

import android.util.Base64;

import java.nio.charset.StandardCharsets;
import java.security.Security;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class SM4Util {
    static {
        // 注册新版 BouncyCastle，移除系统旧版本
        Security.removeProvider("BC");
        Security.addProvider(new BouncyCastleProvider());
    }

    private static final String ALG = "SM4";
    private static final String ECB = "SM4/ECB/PKCS5Padding";
    private static final String CBC = "SM4/CBC/PKCS5Padding";

    private final byte[] key;
    private final byte[] iv;
    private final boolean isCBC;

    public SM4Util(byte[] key, String mode, byte[] iv) {
        this.key = key;
        this.iv = iv;
        this.isCBC = "CBC".equalsIgnoreCase(mode);
    }

    public String Encode(String text) throws Exception {
        Cipher cipher = getCipher(Cipher.ENCRYPT_MODE);
        byte[] out = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));
        return Base64.encodeToString(out, Base64.NO_WRAP);
    }

    public String Decode(String base64) throws Exception {
        Cipher cipher = getCipher(Cipher.DECRYPT_MODE);
        byte[] data = Base64.decode(base64, Base64.NO_WRAP);
        return new String(cipher.doFinal(data), StandardCharsets.UTF_8);
    }

    private Cipher getCipher(int mode) throws Exception {
        Cipher cipher = Cipher.getInstance(isCBC ? CBC : ECB, "BC");
        SecretKeySpec keySpec = new SecretKeySpec(key, ALG);
        if (isCBC)
            cipher.init(mode, keySpec, new IvParameterSpec(iv));
        else
            cipher.init(mode, keySpec);
        return cipher;
    }
}

