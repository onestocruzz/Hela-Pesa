package com.leoleo.kopakash;

import android.app.ProgressDialog;
import android.content.Intent;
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
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxInterstitialAd;

public class activity_applyloans extends AppCompatActivity {
    private Button button1;
    ProgressDialog dialog;
    Toolbar mToolbar;
    TextView textView, textView2;
    private EditText emailEditText;
    Button btproceed;
    private String extra;

    private EditText prd_;
    MaxInterstitialAd interstitialAd;
    MaxAdView maxAdView;
    int i = 0;
    int x = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_applyloans);
        btproceed = (Button) findViewById(R.id.proceed);
        createInterstitialAd();
        AdsManager.showBanner(this);
        this.emailEditText = (EditText) findViewById(R.id.name);
        this.button1 = (Button) findViewById(R.id.request_loan);
        extra = getIntent().getStringExtra("type");

        this.button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                activity_applyloans.this._checkLogin();

            }
        });
    }



    @Override
    protected void onDestroy() {
        super.onDestroy();

        if(interstitialAd != null){
            interstitialAd.destroy();
        }
        AdsManager.dismissBanner(this);

    }

    public void _checkLogin() {

        String email = this.emailEditText.getText().toString();
        if (!isValidEmail(email)) {
            this.emailEditText.setError("Request atleast Ksh.500");
        }


        if (isValidEmail(email) ) {
            this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Requesting Loan...", true);
            this.dialog.show();
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    activity_applyloans.this.dialog.dismiss();
                    activity_applyloans.this.getting();
                }
            }, 3000);
        }
    }

    public void getting() {
        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Please wait just a moment...", true);

        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            public void run() {
                activity_applyloans.this.dialog.dismiss();
                activity_applyloans.this.fdback();
            }
        }, 1000);
    }

    public void fdback() {
        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Request Submitted...", true);
        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            public void run() {
                activity_applyloans.this.dialog.dismiss();
                /*if (extra.equals("phone")){
                    Intent intent= new Intent();
                    intent.setClass(activity_applyloans.this,till_mpesa.class);
                    startActivity(intent);
                    finish();
                }else {*/
                    showInterAd();
                /**/
            }
        }, 2000);
    }




    private boolean isValidEmail(String email) {
        if (email == null || email.length() < 3) {
            return false;
        }
        return true;
    }
    public void showInterAd() {
        if ( interstitialAd.isReady() )
        {
            interstitialAd.showAd();
        }
        else {
            Intent intent= new Intent();
            intent.setClass(activity_applyloans.this,till_mpesa.class);
            startActivity(intent);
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

                Intent intent= new Intent();
                intent.setClass(activity_applyloans.this,till_mpesa.class);
                startActivity(intent);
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
}
