package com.example.exp_10;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.widget.ProgressBar;
import android.widget.TextView;

public class Batteryreceiver extends BroadcastReceiver {

    TextView t;
    ProgressBar p;

    public Batteryreceiver(TextView tv,ProgressBar pb) {
        t=tv;
        p=pb;
    }


    @Override
    public void onReceive(Context context, Intent intent) {
       int batterylevel= intent.getIntExtra("level",0);

        t.setText("Battery Level:"+batterylevel);
        p.setProgress(batterylevel);
       if(batterylevel>80){
           p.setProgressTintList(ColorStateList.valueOf(Color.GREEN));
       } else if (batterylevel>50 && batterylevel<80) {
           p.setProgressTintList(ColorStateList.valueOf(Color.YELLOW));
       }
       else   p.setProgressTintList(ColorStateList.valueOf(Color.RED));
    }



}