package com.leoleo.kopakash;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.google.android.material.navigation.NavigationView;

public class Main2Activity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    Toolbar toolbar;
    ImageButton imageButton;
    AlertDialog.Builder builder;
    ProgressDialog dialog;
    MaxInterstitialAd interstitialAd;

    String countryName = "";
    int activity = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        createInterstitialAd();

        toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setTitle(getResources().getString(R.string.app_name));

        setSupportActionBar(toolbar);

        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);


        final Button button = findViewById(R.id.button_apply);
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Main2Activity.this.dialog = ProgressDialog.show(Main2Activity.this, com.leoleo.kopakash.CommonConfigs.FLAVOR, "Please Wait...", true);
                Main2Activity.this.dialog.show();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        Main2Activity.this.dialog.dismiss();
                        activity = 0;
                        showInterAd();

                    }
                }, 2100);



            }
        });


        final Button buttonstatus = findViewById(R.id.statuss);
        buttonstatus.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                activity = 4;
                Main2Activity.this.dialog = ProgressDialog.show(Main2Activity.this, com.leoleo.kopakash.CommonConfigs.FLAVOR, "Please Wait...", true);
                Main2Activity.this.dialog.show();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        Main2Activity.this.dialog.dismiss();
                        activity = 4;
                        showInterAd();
                    }
                }, 1800);



            }
        });


    }
    public void onBackPressed(){
        this.builder = new AlertDialog.Builder(this, 3);
        this.builder.setTitle(getString(R.string.app_name));
        this.builder.setMessage("Please rate us well. Thank you");
        this.builder.setNegativeButton("RATE APP", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {

                try{

                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("market://details?id=" + Main2Activity.this.getPackageName()));
                    Main2Activity.this.startActivity(intent);

                } catch (ActivityNotFoundException e) {
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("http://play.google.com/store/apps/details?id=" + Main2Activity.this.getPackageName())));
                }

                Toast.makeText(Main2Activity.this, "Thank you for your Rating", Toast.LENGTH_SHORT).show();
            }
        });
        this.builder.setPositiveButton("QUIT APP", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                {
                    Intent a = new Intent(Intent.ACTION_MAIN);
                    a.addCategory(Intent.CATEGORY_HOME);
                    a.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(a);
                }
            }
        });
        this.builder.create().show();

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.activity_main2_drawer, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            Main2Activity.this.startActivity(new Intent( Main2Activity.this, Main2Activity.class));
            // Handle the camera action
        } else if (id == R.id.nav_CRB_Info) {
            activity =3;
            showInterAd();


        } else if (id == R.id.nav_CRB_providers) {
            Main2Activity.this.startActivity(new Intent( Main2Activity.this, ProvidersActivity.class));

        }
        else if(id==R.id.nav_phones){
            Main2Activity.this.startActivity(new Intent( Main2Activity.this, PhonesActivity.class));

        }
        else if (id == R.id.nav_Enquiries_Form) {
            activity =1;
            showInterAd();


        }
        else if (id == R.id.nav_About_Us) {
            activity =2;
            showInterAd();



        }
        else if (id == R.id.nav_share) {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, "Download this " + getString(R.string.app_name) + " loanguide and enjoy https://play.google.com/store/apps/details?id=$packageName");
            startActivity(intent);

        } else if (id == R.id.nav_send) {

            try{
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id="+getPackageName())));
            }
            catch (ActivityNotFoundException e){
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id="+getPackageName())));
            }

            Toast.makeText(this, "Thank you for your Rating", Toast.LENGTH_SHORT).show();

        }

        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }



    public void showInterAd() {
        if ( interstitialAd.isReady() )
        {
            interstitialAd.showAd();
        }
        else {
            if(activity ==0){
                Main2Activity.this.startActivity(new Intent( Main2Activity.this, termscnds.class));

            }else if(activity ==1){
                Main2Activity.this.startActivity(new Intent( Main2Activity.this, Eq_FormActivity.class));
            }else if(activity ==2){
                Main2Activity.this.startActivity(new Intent( Main2Activity.this, MoreActivity.class));
            }else if(activity ==3){
                Main2Activity.this.dialog = ProgressDialog.show(Main2Activity.this, CommonConfigs.FLAVOR, "just a moment...", true);
                Main2Activity.this.dialog.show();
                new Handler().postDelayed(new Runnable() {
                    public void run() {
                        Main2Activity.this.dialog.dismiss();
                        Main2Activity.this.startActivity(new Intent( Main2Activity.this, CRB_InfoActivity.class));
                    }
                }, 2000);

            }else if(activity ==4){
                Main2Activity.this.startActivity(new Intent( Main2Activity.this, StatusActivity.class));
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
                if(activity ==0){
                    Main2Activity.this.startActivity(new Intent( Main2Activity.this, termscnds.class));

                }else if(activity ==1){
                    Main2Activity.this.startActivity(new Intent( Main2Activity.this, Eq_FormActivity.class));
                }else if(activity ==2){
                    Main2Activity.this.startActivity(new Intent( Main2Activity.this, MoreActivity.class));
                }else if(activity ==3){
                    Main2Activity.this.dialog = ProgressDialog.show(Main2Activity.this, CommonConfigs.FLAVOR, "just a moment...", true);
                    Main2Activity.this.dialog.show();
                    new Handler().postDelayed(new Runnable() {
                        public void run() {
                            Main2Activity.this.dialog.dismiss();
                            Main2Activity.this.startActivity(new Intent( Main2Activity.this, CRB_InfoActivity.class));
                        }
                    }, 2000);

                }else if(activity ==4){
                    Main2Activity.this.startActivity(new Intent( Main2Activity.this, StatusActivity.class));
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

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if(interstitialAd != null){
            interstitialAd.destroy();
        }
    }
}
