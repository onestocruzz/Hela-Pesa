package com.leoleo.kopakash;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxInterstitialAd;

public class loginreg extends AppCompatActivity {

    Toolbar mToolbar;
    TextView textView, textView2;
    Button btproceed;
    MaxInterstitialAd interstitialAd;
    MaxAdView maxAdView;
    ProgressDialog dialog;

    int activity = 0;
    int x = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logreg);
        createInterstitialAd();
        AdsManager.showBanner(this);
    }

    public void login(View arg0) {
        activity=0;
        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Please Wait...", true);
        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                loginreg.this.dialog.dismiss();
                showInterAd();
            }
        }, 2750);

    }

    public void register(View arg0) {
        activity=1;
        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Please Wait...", true);
        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                loginreg.this.dialog.dismiss();
                showInterAd();
            }
        }, 2800);

    }
    @Override
    protected void onDestroy() {
        super.onDestroy();

    }
    public void showInterAd() {
        if ( interstitialAd.isReady() )
        {
            interstitialAd.showAd();
        }
        else {
            if ( activity==0 )
            {
                Intent intent= new Intent();
                intent.setClass(loginreg.this,activity_login.class);
                startActivity(intent);
            }
            else if ( activity==1 )
            {
                Intent intent= new Intent();
                intent.setClass(loginreg.this,activity_otpcode.class);
                startActivity(intent);}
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
                if ( activity==0 )
                {
                    Intent intent= new Intent();
                    intent.setClass(loginreg.this,activity_login.class);
                    startActivity(intent);
                }
                else if ( activity==1 )
                {
                    Intent intent= new Intent();
                    intent.setClass(loginreg.this,activity_otpcode.class);
                    startActivity(intent);}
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
