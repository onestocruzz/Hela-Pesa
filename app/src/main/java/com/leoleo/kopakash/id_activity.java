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

public class id_activity extends AppCompatActivity {
    ProgressDialog dialog;
    Toolbar mToolbar;
    TextView textView, textView2;
    Button btproceed;
    private EditText nd_;
    private EditText uphone;
    MaxInterstitialAd interstitialAd;
    private String extra;

    int i = 0;
    int x = 0;
    private Button button1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_id);
        mToolbar = (Toolbar) findViewById(R.id.toolbar1);
        textView = (TextView) findViewById(R.id.tvCountry);
        btproceed = (Button) findViewById(R.id.proceed);

        this.button1 = (Button) findViewById(R.id.request_loan);
        this.uphone = (EditText) findViewById(R.id.phone);
        this.nd_ = (EditText) findViewById(R.id.nd);
        this.button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                id_activity.this._checkLogin();
            }
        });

        createInterstitialAd();
        AdsManager.showBanner(this);
        extra = getIntent().getStringExtra("type");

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
        String phn = this.uphone.getText().toString();
        if (!isValidPhone(phn)) {
            this.uphone.setError("Incorrect Mobile number!");
        }

        String nd = this.nd_.getText().toString();
        if (!isValidID(nd)) {
            this.nd_.setError("Invalid National ID!");
        }


        if (isValidPhone(phn)  && isValidID(nd)) {
            this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Verifying details...", true);
            this.dialog.show();
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    id_activity.this.dialog.dismiss();
                    id_activity.this.fdback();
                }
            }, 2000);
        }
    }


    public void fdback() {
        this.dialog = ProgressDialog.show(this, CommonConfigs.FLAVOR, "Please wait just a moment...", true);
        this.dialog.show();
        new Handler().postDelayed(new Runnable() {
            public void run() {
                id_activity.this.dialog.dismiss();
               /* if (extra.equals("phone")){
                    Intent intent= new Intent();
                    intent.putExtra("type", "phone");
                    intent.setClass(id_activity.this,activity_applyloans.class);
                    startActivity(intent);
                }else {*/
                    showInterAd();
               /* }*/
            }
        }, 2000);
    }

    private boolean isValidPhone(String phn) {
        if (phn == null || phn.length() < 10 || phn.length() > 15) {
            return false;
        }
        return true;
    }

    private boolean isValidID(String nd) {
        if (nd == null || nd.length() < 1 || nd.length() > 20) {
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
            intent.setClass(id_activity.this,MpesaActivity.class);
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
                intent.setClass(id_activity.this,activity_applyloans.class);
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
