package com.example.myapplication;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.ByteArrayOutputStream;
import java.io.File;

import org.json.JSONException;
import org.json.JSONObject;


public class IdCardActivity extends AppCompatActivity {

    private static final int REQUEST_CAMERA = 1001;
    private TextView result;
    private TextView name,nation,sex,birth,address,idnum;
    private Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_id_card);

        Button btnTakePhoto = findViewById(R.id.btn_take_photo);
        result = findViewById(R.id.tv_result);
        name = findViewById(R.id.tv_name);
        nation = findViewById(R.id.tv_nation);
        sex = findViewById(R.id.tv_sex);
        birth = findViewById(R.id.tv_birth);
        address = findViewById(R.id.tv_address);
        idnum = findViewById(R.id.tv_idnum);

        btnTakePhoto.setOnClickListener(v -> openCamera());
    }


    private void openCamera() {
        try {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

            File photoFile = new File(getExternalCacheDir(), "idcard.jpg");
            if (photoFile.exists()) {
                photoFile.delete();
            }
            photoFile.createNewFile();

            imageUri = FileProvider.getUriForFile(
                    this,
                    getPackageName() + ".fileprovider",
                    photoFile
            );
            Log.e("lwj", "imageUri = " + imageUri);


            intent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);

            startActivityForResult(intent, REQUEST_CAMERA);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CAMERA && resultCode == RESULT_OK) {
            try {
                Bitmap bitmap = BitmapFactory.decodeStream(
                        getContentResolver().openInputStream(imageUri)
                );
                uploadToTencent(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private String bitmapToBase64(Bitmap bitmap) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, baos);
        return Base64.encodeToString(baos.toByteArray(), Base64.NO_WRAP);
    }


    private void uploadToTencent(Bitmap bitmap) {
        String base64Image = bitmapToBase64(bitmap);


        new Thread(() -> {
            try {
                JSONObject body = new JSONObject();
                body.put("ImageBase64", base64Image);
                body.put("CardSide", "FRONT");
                String resp = TencentOcrUtil.post(body.toString());

                // 回到主线程更新 UI
                runOnUiThread(() -> {
                    try {
                        JSONObject RespJson = new JSONObject(resp);
                        JSONObject root = new JSONObject(resp);

                        // 取 Response 对象
                        JSONObject response = root.getJSONObject("Response");

                        String Name = response.getString("Name");
                        String Sex = response.getString("Sex");
                        String Nation = response.getString("Nation");
                        String Birth = response.getString("Birth");
                        String Address = response.getString("Address");
                        String IdNum = response.getString("IdNum");
                        name.append(Name);
                        sex.append(Sex);
                        nation.append(Nation);
                        idnum.append(IdNum);
                        address.append(Address);
                        birth.append(Birth);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                });

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }


}