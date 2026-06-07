package com.leoleo.kopakash;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.facebook.ads.AdView;

public class StatusActivity extends AppCompatActivity {
    public static final String DEFAULT = "N/A";
    public TextView tex2;

    private Context context;
    ProgressDialog dialog;
    private AdView adView;
    AdView.AdViewLoadConfig kAdViewLoadConfig;
    MaxInterstitialAd interstitialAd;
    int i = 0;
    int x = 0;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_status);
        createInterstitialAd();

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(R.string.app_name);

        context = this.getApplicationContext();

    }
    public void back(View arg0) {
        StatusActivity.this.startActivity(new Intent(StatusActivity.this, Main2Activity.class));
    }

    public void reapply(View arg0) {
        dialog = ProgressDialog.show(StatusActivity.this, CommonConfigs.FLAVOR, "Loading...", true);
        dialog.show();
        new Handler().postDelayed(new Runnable() {
            public void run() {
                StatusActivity.this.dialog.dismiss();
                showInterAd();
                StatusActivity.this.startActivity(new Intent(StatusActivity.this,termscnds.class));
            }
        }, 3000);

    }


    @Override
    protected void onDestroy() {

        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
        super.onDestroy();
    }
    public void showInterAd() {
        if ( interstitialAd.isReady() )
        {
            interstitialAd.showAd();
        }
        else {
            StatusActivity.this.startActivity(new Intent(StatusActivity.this,termscnds.class));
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
                StatusActivity.this.startActivity(new Intent(StatusActivity.this,termscnds.class));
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