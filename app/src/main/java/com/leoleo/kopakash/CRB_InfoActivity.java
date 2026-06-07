package com.leoleo.kopakash;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;

import android.widget.TextView;


public class CRB_InfoActivity extends AppCompatActivity {
Toolbar toolbar;
    TextView textView;

    int i = 0;
    int x = 0;


    ProgressDialog dialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crb__info);

        toolbar = (Toolbar) findViewById(R.id.toolbar1);
        toolbar.setTitle(getResources().getString(R.string.crb_info));
        textView=(TextView)findViewById(R.id.tvCountry);
        textView.setText(getResources().getString(R.string.crb_detaik));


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
