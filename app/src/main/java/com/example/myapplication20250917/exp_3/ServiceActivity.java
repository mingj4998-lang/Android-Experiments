package com.example.myapplication20250917.exp_3;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;

import com.example.myapplication20250917.R;

import androidx.appcompat.app.AppCompatActivity;

import android.os.IBinder;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class ServiceActivity extends AppCompatActivity {

    Button button1,button2,button3,button4;

    TextView textView1,textView2;

    int[] songs={
        R.raw.music1,R.raw.music2
    };
    MyService2.MyBinder binder;

    private int selectedSongIndex=0;//默认选择第一首歌

  //  BroadcastReceiver receiver;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service);

        button1=findViewById(R.id.mbutton1);
        button2=findViewById(R.id.mbutton2);
        button3=findViewById(R.id.mbutton3);
        button4=findViewById(R.id.mbutton4);

        textView1=findViewById(R.id.servicetv1);
        textView2=findViewById(R.id.servicetv2);

        Intent intent1=new Intent(this,MyService1.class);//非绑定式播放
        Intent intent2=new Intent(this,MyService2.class);//绑定式播放

        // 申请接收短信的权限
//        ActivityCompat.requestPermissions(this,
//                new String[]{"android.permission.RECEIVE_SMS"}, 100);
        //动态广播接收器，监听系统或应用发送的广播，收到广播后启动服务
//        receiver=new BroadcastReceiver() {
//            @Override
//            public void onReceive(Context context, Intent intent) {
//                Intent intent1=new Intent(context, MyService1.class);
//                context.startService(intent1);
//            }
//        };
        //指定监听短信接收广播
//        IntentFilter filter=new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
//        registerReceiver(receiver,filter);

        textView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedSongIndex=0;//选择第一首歌
                Toast.makeText(ServiceActivity.this, "已选择歌曲1，点击播放按钮开始播放", Toast.LENGTH_SHORT).show();
            }
        });

        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedSongIndex=1;//选择第二首歌
                Toast.makeText(ServiceActivity.this,"已选择歌曲2，点击播放按钮开始播放",Toast.LENGTH_SHORT).show();
            }
        });

        ServiceConnection connection=new ServiceConnection() {
            @Override
            public void onServiceConnected(ComponentName name, IBinder service) {
                //binder是Activity与Service之间的代理，相当于“遥控器”
                binder=(MyService2.MyBinder)service;
                binder.myplayer();
            }
            @Override
            public void onServiceDisconnected(ComponentName name) {
                binder=null;
            }
        };



        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("zjm","startService1");
                intent1.putExtra("song",selectedSongIndex);
                startService(intent1);
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("zjm","stopService1");
                stopService(intent1);
            }
        });

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("zjm","bindService2");
                intent2.putExtra("song",selectedSongIndex);
                bindService(intent2,connection,BIND_AUTO_CREATE);
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("zjm","unbindService2");
                unbindService(connection);
            }
        });
    }


    // 处理权限结果的代码：
//    @SuppressLint("MissingSuperCall")
//    @Override
//    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
//        if (requestCode == 100 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//            // 权限拿到了
//        }
//    }
}