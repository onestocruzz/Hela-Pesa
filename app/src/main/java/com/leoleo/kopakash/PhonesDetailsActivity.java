package com.leoleo.kopakash;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;

public class PhonesDetailsActivity extends AppCompatActivity {
    private TextView txtPhoneName;
    private MaterialButton btnProceed;
    ProgressDialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phones_details);
        txtPhoneName = findViewById(R.id.txtPhoneName);
        btnProceed = findViewById(R.id.btnProceed);

        String phoneName = getIntent().getStringExtra("phoneName");
        txtPhoneName.setText(phoneName);

       /* btnProceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog = ProgressDialog.show(PhonesDetailsActivity.this, CommonConfigs.FLAVOR, "Please Wait...", true);
                dialog.show();
                new Handler().postDelayed(new Runnable() {
                    public void run() {
                        dialog.dismiss();
                        Intent intent = new Intent();
                        intent.putExtra("type", "phone");
                        intent.setClass(PhonesDetailsActivity.this, terms.class);
                        startActivity(intent);
                    }
                }, 1500);

            }
        });*/
    }
}