package com.example.myapplication;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;

import java.util.List;

public class MyService1 extends Service {

    MediaPlayer mediaPlayer;

    public MyService1() {

    }

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d("lwj","onCreate非绑定式");
    }

    @Override
    public void onStart(Intent intent, int startId) {
        super.onStart(intent, startId);
        Log.d("lwj","onStart非绑定式");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        int song= intent.getIntExtra("song",666);
        if(mediaPlayer != null) mediaPlayer.stop();
        mediaPlayer = MediaPlayer.create(this,song);
        mediaPlayer.start();
        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public void onDestroy() {
        mediaPlayer.stop();
        super.onDestroy();
        Log.d("lwj","onDestroy非绑定式");
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }
}