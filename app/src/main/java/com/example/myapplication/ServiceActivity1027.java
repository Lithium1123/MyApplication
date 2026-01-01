package com.example.myapplication;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.IBinder;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.navigation.ui.AppBarConfiguration;
import com.example.myapplication.databinding.ActivityService1027Binding;

public class ServiceActivity1027 extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityService1027Binding binding;

    private Button button1;
    private Button button2;
    private Button button3, button4;

    private TextView tv1,tv2;

    private BroadcastReceiver receiver;

    private MyService2.PlayBinder binder;
    // 绑定服务相关变量

    int[] songs = {
            R.raw.bgm1,
            R.raw.bgm2
    };

    private ServiceConnection serviceConnection;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service1027);

        button1 = findViewById(R.id.button6);
        button2 = findViewById(R.id.button7);
        button3 = findViewById(R.id.button8);
        button4 = findViewById(R.id.button9);


        // 初始化 ServiceConnection
        serviceConnection = new ServiceConnection() {
            @Override
            public void onServiceConnected(ComponentName componentName, IBinder service) {
                // 获取代理对象
                binder = (MyService2.PlayBinder) service;
                // 调用服务方法
                binder.MyMethod();
                Toast.makeText(ServiceActivity1027.this, "服务已绑定", Toast.LENGTH_SHORT).show();
            }
            @Override
            public void onServiceDisconnected(ComponentName componentName) {
                binder = null;
                Toast.makeText(ServiceActivity1027.this, "服务解除绑定", Toast.LENGTH_SHORT).show();
            }
        };


        tv1 = findViewById(R.id.textView7);
        tv2 = findViewById(R.id.textView6);

        ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.RECEIVE_SMS},100);


        Intent intent1 = new Intent(this, MyService1.class);  //非绑定式服务
        Intent intent2 = new Intent(getApplicationContext(), MyService2.class);  //绑定式服务


        receiver = new BroadcastReceiver(){
            @Override
            public void onReceive(Context context, Intent intent) {
                Intent intent1 = new Intent(context,MyService1.class);
                context.startService(intent1);
            }
        };

        IntentFilter filter = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
        registerReceiver(receiver,filter);

        tv1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent1.putExtra("song",songs[0]);
            }
        });

        tv2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent1.putExtra("song",songs[1]);
            }
        });


        // 非绑定服务的按钮（保持原样）
        button1.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                startService(intent1);
                Toast.makeText(ServiceActivity1027.this, "非绑定式开始", Toast.LENGTH_SHORT).show();
            }
        });

        button2.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                stopService(intent1);
                Toast.makeText(ServiceActivity1027.this, "非绑定式结束", Toast.LENGTH_SHORT).show();
            }
        });

        // 绑定服务的按钮
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bindService(intent2,serviceConnection,BIND_AUTO_CREATE);
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                unbindService(serviceConnection);
            }
        });
    }

    @Override
    @SuppressLint("MissingSuperCall")
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
       if(requestCode == 100 && grantResults[0] == PackageManager.PERMISSION_GRANTED){

       }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("lwj","DestroyService");
    }
}