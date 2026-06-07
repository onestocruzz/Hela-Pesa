package com.leoleo.kopakash;

import android.app.ProgressDialog;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;

import android.view.View;

public class ProvidersActivity extends AppCompatActivity {
    Toolbar toolbar;


    int i = 0;
    int x = 0;
    int activity = 0;

    ProgressDialog dialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_providers);

        toolbar = (Toolbar) findViewById(R.id.toolbar1);
        toolbar.setTitle(getResources().getString(R.string.crb_prov));

    }

    public void next(View arg0) {
        startActivity(new Intent(this, Provide1Activity.class));
          }
    public void nextb(View arg0){
        startActivity(new Intent(this, Provider2Activity.class));
    }
    public void nexta(View arg0) {
        startActivity(new Intent(this, Provide3Activity.class));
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
