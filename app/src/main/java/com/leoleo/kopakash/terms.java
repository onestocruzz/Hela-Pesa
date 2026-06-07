package com.leoleo.kopakash;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

public class terms extends AppCompatActivity {

    Toolbar mToolbar;
    TextView textView, textView2;
    Button btproceed;
    private MaterialButton btnProceed, btnCancel;
    private LinearLayout linrButtons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terms);
        btnCancel = findViewById(R.id.btnCancel);
        btnProceed = findViewById(R.id.btnProceed);
        linrButtons = findViewById(R.id.linrButtons);
        linrButtons.setVisibility(View.GONE);

        if (getIntent().hasExtra("type")){
            linrButtons.setVisibility(View.VISIBLE);
        }

        btnCancel.setOnClickListener(v ->{finish();});
        btnProceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent();
                intent.putExtra("type", "phone");
                intent.setClass(terms.this,applyloans5.class);
                startActivity(intent);
            }
        });
    }


        public void button2 (View arg0){

            Intent intent = new Intent();
            intent.setClass(terms.this, loginreg.class);
            startActivity(intent);
        }

    @Override
    protected void onDestroy() {
        super.onDestroy();

    }
}
