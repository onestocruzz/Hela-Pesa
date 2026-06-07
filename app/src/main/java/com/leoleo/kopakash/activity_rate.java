package com.leoleo.kopakash;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class activity_rate extends AppCompatActivity {
    ProgressDialog dialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rate);
    }

    public void next(View arg0) {
        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Searching for App in playstore...", true);
        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            public void run() {
                activity_rate.this.dialog.dismiss();
                activity_rate.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + activity_rate.this.getPackageName())));
            }
        }, 3000);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

}







