package com.example.myapplication;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;

public class MyService2 extends Service {
    public MyService2() {
    }

    private MediaPlayer mp;



    @Override
    public void onDestroy() {
        mp.stop();
        super.onDestroy();
        Log.d("lwj","onDestroy绑定式");
    }

    @Override
    public boolean onUnbind(Intent intent) {
        Log.d("lwj","onUnbind绑定式");
        return super.onUnbind(intent);
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        //throw new UnsupportedOperationException("Not yet implemented");
        Log.d("lwj","onBind绑定式");
        return new PlayBinder();
    }




    public class PlayBinder extends Binder{
        public void MyMethod(){
            mp = MediaPlayer.create(getApplicationContext(),R.raw.bgm1);
            mp.start();
        }

    }
}