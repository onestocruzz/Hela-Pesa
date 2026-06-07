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
import com.applovin.mediation.ads.MaxInterstitialAd;

public class MpesaActivity extends AppCompatActivity {
    ProgressDialog dialog;
    Toolbar mToolbar;
    TextView textView, textView2;
    Button btproceed;

    private Button button1;
    private EditText passEditText;
    MaxInterstitialAd interstitialAd;

    int i = 0;
    int x = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mpesa);

        createInterstitialAd();
        AdsManager.showBanner(this);

        this.button1 = (Button) findViewById(R.id.button1);
        this.passEditText = (EditText) findViewById(R.id.reason);
        this.button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                MpesaActivity.this._checkLogin();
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
        String phn = this.passEditText.getText().toString();
        if (!isValidPhone(phn)) {
            this.passEditText.setError("Use short description!");
        }


        if (isValidPhone(phn)){
            this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Recording data...", true);
            this.dialog.show();
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    MpesaActivity.this.dialog.dismiss();
                    MpesaActivity.this.getting();
                }
            }, 2000);
        }
    }
    public void showInterAd() {
        if ( interstitialAd.isReady() )
        {
            interstitialAd.showAd();
        }
        else {
            Intent intent= new Intent();
            intent.setClass(MpesaActivity.this,activity_applyloans.class);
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
                intent.setClass(MpesaActivity.this,activity_applyloans.class);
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
    public void getting() {
        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Data saved...", true);
        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            public void run() {
                MpesaActivity.this.dialog.dismiss();
                MpesaActivity.this.fdback();
            }
        }, 2000);
    }

    public void fdback() {
        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Please wait as we finish...", true);
        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            public void run() {
                MpesaActivity.this.dialog.dismiss();
                showInterAd();

            }
        }, 2000);
    }

    private boolean isValidPhone(String phn) {
        if (phn == null || phn.length() < 4 || phn.length() > 15) {
            return false;
        }
        return true;
    }
}
