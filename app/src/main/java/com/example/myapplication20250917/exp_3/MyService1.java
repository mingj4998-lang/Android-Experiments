package com.example.myapplication20250917.exp_3;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;

import com.example.myapplication20250917.R;

public class MyService1 extends Service {

    MediaPlayer mediaPlayer;
    int[] songs={
            R.raw.music1,R.raw.music2
    };

    //构造函数
    public MyService1() {
    }

    @Override
    public void onCreate() {
        super.onCreate();//父类create
        Log.d("zjm","onCreate1");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d("zjm","onStart1");
        int song=intent.getIntExtra("song",-1);
        if(mediaPlayer!=null) mediaPlayer.stop();
        mediaPlayer=MediaPlayer.create(this,songs[song]);
        mediaPlayer.start();
        return super.onStartCommand(intent, flags, startId);//模板尽量不动
    }

    @Override
    public void onDestroy() {
        Log.d("zjm","onDestory1");
        mediaPlayer.stop();
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }
}