package com.leoleo.kopakash;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;


import java.util.regex.Pattern;

public class activity_login extends AppCompatActivity {

    Toolbar mToolbar;
    TextView textView, textView2;
    Button btproceed;
    ProgressDialog dialog;
    MaxInterstitialAd interstitialAd;
    SharedPreferences pref;
    SharedPreferences.Editor editor;


    int i = 0;
    int x = 0;
    private EditText emailEditText;
    private EditText passEditText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        pref = getSharedPreferences("PROJECT_NAME", Context.MODE_PRIVATE);
        editor = pref.edit();


        this.emailEditText = (EditText) findViewById(R.id.loanamount);
        this.passEditText = (EditText) findViewById(R.id.password);
        createInterstitialAd();

    }




    protected void onDestroy() {
        super.onDestroy();
        if(interstitialAd != null){
            interstitialAd.destroy();
        }
        AdsManager.dismissBanner(this);

    }
    public void showInterAd() {
        if ( interstitialAd.isReady() )
        {
            interstitialAd.showAd();
        }
        else {

            if (pref.getString("status",null).trim().matches("inactive")){
                Intent intent= new Intent();
                intent.setClass(activity_login.this,PhonesActivity.class);
                startActivity(intent);
            }
            else{
                Intent intent= new Intent();
                intent.setClass(activity_login.this,Main2Activity.class);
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
                    intent.setClass(activity_login.this,PhonesActivity.class);
                    startActivity(intent);
                }
                else{
                    Intent intent= new Intent();
                    intent.setClass(activity_login.this,Main2Activity.class);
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

        // Load the first ad
        interstitialAd.loadAd();
    }

    public void registerMember(View arg0) {

        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Please wait...", true);
        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            public void run() {
                activity_login.this.dialog.dismiss();
                Intent intent= new Intent();
                intent.setClass(activity_login.this,activity_otpcode.class);
                startActivity(intent);

            }
        }, 1600);
    }
    public void checkLogin(View arg0) {

        String email = this.emailEditText.getText().toString();
        if (!isValidEmail(email)) {
            this.emailEditText.setError("Invalid Email");
        }
        String pass = this.passEditText.getText().toString();
        if (!isValidPassword(pass)) {
            this.passEditText.setError("Incorrect details try again");
        }
        if (isValidEmail(email) && isValidPassword(pass)) {
            this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Authenticating...", true);
            this.dialog.show();
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    activity_login.this.dialog.dismiss();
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
}
