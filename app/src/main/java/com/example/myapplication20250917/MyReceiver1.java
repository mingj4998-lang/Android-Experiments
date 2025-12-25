package com.example.myapplication20250917;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.example.myapplication20250917.exp_3.MyService1;

public class MyReceiver1 extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // TODO: This method is called when the BroadcastReceiver is receiving
        // an Intent broadcast.
        //this指针只存在与content或context里，其子类是activity和service，receiver里不能直接用stateservice
        //this.startService()
        Intent intent1=new Intent(context, MyService1.class);
        context.startService(intent1);
    }
}