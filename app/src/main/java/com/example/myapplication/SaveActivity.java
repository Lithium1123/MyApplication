package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import com.example.myapplication.Utils.SM4Util;

import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.symmetric.SM4;


public class SaveActivity extends AppCompatActivity {

    private Button button1,button2,button3;
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final int IV_LENGTH = 16; // 128 bits

    FileOutputStream outputStream; //写入覆盖
    FileInputStream inputStream;

    FileOutputStream outputStream2;

    @SuppressLint("MissingInflatedId")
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

        SharedPreferences sp = getSharedPreferences("li", Context.MODE_PRIVATE);


        button1 = findViewById(R.id.button10);
        button2 = findViewById(R.id.button11);
        button3 = findViewById(R.id.button12);


        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences.Editor edit = sp.edit();
                String str;
                try {
                    str = encrypt("li".getBytes(),"1234567890123456");
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                edit.putString("name",str);
                edit.putInt("age",45);
                edit.commit();
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = sp.getString("name", "");
                int age = sp.getInt("age", 1);
                String s = name + "/" +age;
                Toast.makeText(SaveActivity.this,s,Toast.LENGTH_LONG).show();

            }
        });

        File f1  = createTextFile(this,"test1.txt","hahaha");
        File f2 = createTextFile(this,"test2.txt","");


        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {

                    SM4 sm4 = SmUtil.sm4(generateKey());
                    byte[] encryptdata = sm4.encrypt(fileToBytes(f1));
                    writeBytesToFile(encryptdata, f2);
                } catch (Exception e) {
                    Log.d("lithium","encfail");
                    e.printStackTrace();
                    throw new RuntimeException(e);
                }
            }
        });

    }

    public static String encrypt(byte[] data, String Key) throws Exception {
        // 生成随机IV
        byte[] iv = new byte[IV_LENGTH];
        SecureRandom random = new SecureRandom();
        random.nextBytes(iv);

        byte[] key = Key.getBytes();
        // 创建密钥规格
        SecretKeySpec keySpec = new SecretKeySpec(key, ALGORITHM);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        // 初始化加密器
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);

        // 执行加密
        byte[] encrypted = cipher.doFinal(data);

        // 合并IV和加密数据
        byte[] combined = new byte[iv.length + encrypted.length];
        System.arraycopy(iv, 0, combined, 0, iv.length);
        System.arraycopy(encrypted, 0, combined, iv.length, encrypted.length);

        return Base64.encodeToString(combined, Base64.NO_WRAP);
    }

    public static byte[] fileToBytes(File file) {
        byte[] buffer = null;
        try (FileInputStream fis = new FileInputStream(file);
             ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            byte[] b = new byte[1024];
            int n;
            while ((n = fis.read(b)) != -1) {
                bos.write(b, 0, n);
            }
            buffer = bos.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return buffer;
    }

    public static boolean writeBytesToFile(byte[] bytes, File f2) {
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream(f2);
            fos.write(bytes);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }



    public static byte[] generateKey(){
        byte[] key = new byte[16];
        new SecureRandom().nextBytes(key);
        return key;
    }

    private static File createTextFile(Context context, String filename, String content) {
        FileOutputStream out = null;
        try {
            out = context.openFileOutput(filename, Context.MODE_PRIVATE);

            // 写入内容
            if (content != null) {
                out.write(content.getBytes());
            }

            return new File(context.getFilesDir(), filename);

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }




}