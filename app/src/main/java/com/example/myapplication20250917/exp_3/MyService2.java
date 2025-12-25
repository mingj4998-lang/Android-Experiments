package com.example.myapplication20250917.exp_3;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;

import com.example.myapplication20250917.R;

public class MyService2 extends Service {

    MediaPlayer mediaPlayer;
    int[] songs={
            R.raw.music1,R.raw.music2
    };
    private int song;

    //构造函数
    public MyService2() {
    }

    @Override
    public void onCreate() {
        Log.d("zjm","onCreate2");
        super.onCreate();//父类create
    }

    @Override
    public void onDestroy() {
        Log.d("zjm","onDestory2");
        mediaPlayer.stop();
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        Log.d("zjm","onBind2");
        song=intent.getIntExtra("song",-1);
        return (IBinder) new MyBinder();
    }

    public class MyBinder extends Binder {
        public void myplayer(){
            mediaPlayer=MediaPlayer.create(getApplicationContext(), songs[song]);
            mediaPlayer.start();
        }
    }
}