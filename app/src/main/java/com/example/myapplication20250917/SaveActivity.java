package com.example.myapplication20250917;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.util.Base64;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.Security;

import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.symmetric.SM4;

public class SaveActivity extends AppCompatActivity {

    private static final String KEY = "1234567890123456";
    File inputFile,outputFile;

    Button button1, button2, button3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_save);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SharedPreferences sp = getSharedPreferences("zjm", Context.MODE_PRIVATE);

        button1 = findViewById(R.id.savebutton1);
        button2 = findViewById(R.id.savebutton2);
        button3 = findViewById(R.id.savebutton3);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                String str = encrypt("zjm////00");
                editor.putString("name", str);
                editor.putInt("age", 20);
                editor.commit();
            }
        });



        //Context context=this;
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s = sp.getString("name", "")
                        + "/" + sp.getInt("age", 18);
                Toast.makeText(getApplicationContext(), s, Toast.LENGTH_LONG).show();

            }
        });

        String key=Base64.encodeToString(generateKey(),Base64.NO_WRAP);
        File f1=createTextFile(this,"file1.txt");
        File f2=createTextFile(this,"file2.txt");
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String str="zjm...";
                byte[] data=str.getBytes(StandardCharsets.UTF_8);

                Log.d("zjm","processFile....");

                encryptFile(key,f1,f2);
            }
        });


    }
    public String encrypt (String content){
        try {
            SecretKeySpec key = new SecretKeySpec(KEY.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] encrypted = cipher.doFinal(content.getBytes());
            return Base64.encodeToString(encrypted, Base64.DEFAULT);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] generateKey() {
        byte[] key = new byte[16]; // 128 bit
        new SecureRandom().nextBytes(key);
        return key;
    }

    public static void encryptFile(String key, File inputFile, File outputFile) {
        // 解码 Base64 密钥
        byte[] keyBytes = Base64.decode(key, Base64.NO_WRAP);

        // 使用 Hutool 的 SM4
        SM4 sm4 = SmUtil.sm4(keyBytes);

        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            byte[] fileData = new byte[(int) inputFile.length()];
            fis.read(fileData);

            byte[] encryptedData = sm4.encrypt(fileData);
            fos.write(encryptedData);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static File createTextFile(Context context, String fileName) {
        try {
            // 直接使用 Context 的 openFileOutput 方法
            FileOutputStream out = context.openFileOutput(fileName, Context.MODE_PRIVATE);
            out.write("".getBytes());
            out.close();

            File file = new File(context.getFilesDir(), fileName);
            Log.d("FileCreation", "文件创建成功: " + file.getAbsolutePath());
            return file;

        } catch (IOException e) {
            Log.e("FileCreation", "文件创建失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}