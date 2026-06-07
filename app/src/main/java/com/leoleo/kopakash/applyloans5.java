package com.leoleo.kopakash;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;

public class applyloans5 extends AppCompatActivity {
    private CheckBox checkBox;
    boolean ckd = true;
    ProgressDialog dialog;
    MaxInterstitialAd interstitialAd;
    private String extra;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_applyloans5);
        createInterstitialAd();
        extra = getIntent().getStringExtra("type");
    }

    public void next(View arg0) {
        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Saving .. Please Wait...", true);
        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            public void run() {
                dialog.dismiss();
                /*if (extra.equals("phone")){
                    Intent intent= new Intent();
                    intent.putExtra("type", "phone");
                    intent.setClass(applyloans5.this,id_activity.class);
                    startActivity(intent);
                }else {*/
                    showInterAd();
                /**/
            }
        }, 1500);
    }
    public void back(View arg0) {
        startActivity(new Intent(this, com.leoleo.kopakash.applyloans4.class));
    }
    public void showInterAd() {
        if ( interstitialAd.isReady() )
        {
            interstitialAd.showAd();
        }
        else {
                Intent intent= new Intent();
                intent.setClass(applyloans5.this,applyloans6.class);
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
                intent.setClass(applyloans5.this,applyloans6.class);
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
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(interstitialAd != null){
            interstitialAd.destroy();
        }

    }
}
