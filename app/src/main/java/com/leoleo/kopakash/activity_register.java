package com.leoleo.kopakash;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;

import java.util.regex.Pattern;

public class activity_register extends AppCompatActivity {

    Toolbar mToolbar;
    TextView textView, textView2;
    Button btproceed;
    private EditText passEditText;
    private TextView txtVw;
    private EditText uname;
    private EditText uphone;
    private CheckBox checkBox;
    boolean ckd = true;
    ProgressDialog dialog;
    private EditText emailEditText;
    MaxInterstitialAd interstitialAd;

    SharedPreferences pref;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        this.emailEditText = (EditText) findViewById(R.id.loanamount);
        this.passEditText = (EditText) findViewById(R.id.password);
        this.uname = (EditText) findViewById(R.id.name);
        this.uphone = (EditText) findViewById(R.id.phone);
        this.checkBox = (CheckBox) findViewById(R.id.checkbox_id);
//        dbAdapter = new DBAdapter(this);
//        dbHelper = new DBHelper(this);
//        prefManager = new PrefManager(this);
        createInterstitialAd();
        AdsManager.showBanner(this);

        pref = getSharedPreferences("PROJECT_NAME", Context.MODE_PRIVATE);
        editor = pref.edit();

    }




    @Override
    protected void onDestroy() {
        super.onDestroy();

        if(interstitialAd != null){
            interstitialAd.destroy();
        }
    }

    public void readMore(View arg0) {
        startActivity(new Intent(this, terms.class));
    }

    public void checkLogin(View arg0) {
        String email = this.emailEditText.getText().toString();
        if (!isValidEmail(email)) {
            this.emailEditText.setError("Invalid Email!");
        }
        String pass = this.passEditText.getText().toString();
        if (!isValidPassword(pass)) {
            this.passEditText.setError("Weak Password!");
        }

        String un = this.uname.getText().toString();
        if (!isValidPassword(un)) {
            this.uname.setError("Incomplete Name!");
        }
        if (!chkBox()) {
            this.checkBox.setError("Agree to our terms!");
        }
        if (isValidEmail(email) && isValidPassword(pass) && chkBox()  && isValidName(un)) {
            this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Registering...", true);
            this.dialog.show();
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    showInterAd();
                }
            }, 3000);
        }
    }

    private boolean isValidEmail(String email) {
        return Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$").matcher(email).matches();
    }

    private boolean isValidPassword(String pass) {
        if (pass == null || pass.length() < 4) {
            return false;
        }
        return true;
    }



    private boolean isValidName(String un) {
        if (un == null || un.length() < 4) {
            return false;
        }
        return true;
    }

    public boolean chkBox() {
        if (this.checkBox.isChecked()) {
            this.ckd = true;
        }
        if (!this.checkBox.isChecked()) {
            this.ckd = false;
        }
        return this.ckd;
    }
    public void showInterAd() {
        if ( interstitialAd.isReady() )
        {
            interstitialAd.showAd();
        }
        else {

            if (pref.getString("status",null).trim().matches("inactive")){
                Intent intent= new Intent();
                intent.setClass(activity_register.this,activity_login.class);
                startActivity(intent);
            }
            else{
                Intent intent= new Intent();
                intent.setClass(activity_register.this,Main2Activity.class);
                startActivity(intent);
            }


        }
    }
    void createInterstitialAd()
    {
        interstitialAd = new MaxInterstitialAd( getString(R.string.applovin_InterAd), this );
        interstitialAd.setListener(new MaxAdListener() {
            @Override
            public void onAdLoaded(MaxAd ad) {

            }

            @Override
            public void onAdDisplayed(MaxAd ad) {

            }

            @Override
            public void onAdHidden(MaxAd ad) {

                if (pref.getString("status",null).trim().matches("inactive")){
                    Intent intent= new Intent();
                    intent.setClass(activity_register.this,activity_login.class);
                    startActivity(intent);
                }
                else{
                    Intent intent= new Intent();
                    intent.setClass(activity_register.this,Main2Activity.class);
                    startActivity(intent);
                }

            }

            @Override
            public void onAdClicked(MaxAd ad) {

            }

            @Override
            public void onAdLoadFailed(String adUnitId, MaxError error) {
                interstitialAd.loadAd();
            }

            @Override
            public void onAdDisplayFailed(MaxAd ad, MaxError error) {
                interstitialAd.loadAd();

            }
        });

        interstitialAd.loadAd();
    }
}
