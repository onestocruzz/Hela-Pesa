package com.leoleo.kopakash;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;

import androidx.multidex.MultiDex;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageLoader;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.onesignal.OneSignal;
import com.facebook.FacebookSdk;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.appevents.AppEventsLogger;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;


public class app extends Application {
    private static final String ONESIGNAL_APP_ID = "02aa0c46-3f1e-4839-9101-64637602b91c";
    public static final String TAG = app.class.getSimpleName();
    private PrefManager prefManager;
    private RequestQueue mRequestQueue;
    private ImageLoader mImageLoader;
    //  private MyPreferenceManager pref;
    //public static VolleySingleton volleyQueueInstance;
    private static app mInstance;
    @Override
    public void onCreate() {
        super.onCreate();
        AudienceNetworkAds.initialize(this);
        FacebookSdk.sdkInitialize(this);
        AppEventsLogger.activateApp(this);
        OneSignal.setLogLevel(OneSignal.LOG_LEVEL.VERBOSE, OneSignal.LOG_LEVEL.NONE);


        AppLovinSdk.getInstance( this ).setMediationProvider( "max" );
        AppLovinSdk.initializeSdk( this, new AppLovinSdk.SdkInitializationListener() {
            @Override
            public void onSdkInitialized(final AppLovinSdkConfiguration configuration)
            {

            }
        } );


        // OneSignal Initialization
        OneSignal.initWithContext(this);
        OneSignal.setAppId(ONESIGNAL_APP_ID);



        mInstance = this;
        MultiDex.install(this);
        //instantiateVolleyQueue();
        //FacebookSdk.sdkInitialize(getApplicationContext());
        //AppEventsLogger.activateApp(this);
        // register to be informed of activities starting up

        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {

            @Override
            public void onActivityCreated(Activity activity,
                                          Bundle savedInstanceState) {
                // new activity created; force its orientation to portrait
                activity.setRequestedOrientation(
                        ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);

            }

            @Override
            public void onActivityStarted(Activity activity) {

            }

            @Override
            public void onActivityResumed(Activity activity) {

            }

            @Override
            public void onActivityPaused(Activity activity) {

            }

            @Override
            public void onActivityStopped(Activity activity) {

            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {

            }

            @Override
            public void onActivityDestroyed(Activity activity) {

            }

        });

        prefManager = new PrefManager(this);
        final String url = "https://kopeshacredit.com/prd/gettill?appname=kopesha";
        System.out.println("transaurl==>"+url);
        // StringRequest stringRequest=new StringRequest(Request.Method.POST, EndPoints.SENT_TRANS, new Response.Listener<String>() {

        //  final JsonArrayRequest signUpReq = new JsonArrayRequest(Request.Method.POST,url, new Response.Listener<JSONArray>() {
        GsonBuilder gsonBuilder=new GsonBuilder();
        final Gson gson=gsonBuilder.create();

        JsonArrayRequest stringRequest=new JsonArrayRequest(url, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                // Log.e(TAG,response);
                // @Override
                for (int i = 0; i < response.length(); i++) {
                    try {

                        JSONObject jsonObject2 =response.getJSONObject(i);
                        String message=jsonObject2.optString("message");
                        System.out.println("transaurl==>"+jsonObject2);
                        SharedPreferences sharedPreferences3 =
                                PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
                        SharedPreferences.Editor editor = sharedPreferences3.edit();



                        editor.putString ("tillnumber", jsonObject2.optString("tillnumber"));
                        editor.putString ("tillname", jsonObject2.optString("companyname"));

                        editor.commit();
                        //if(message.contains("successful")){
                        String   tillname=jsonObject2.optString("companyname");

                        String  mpesatill=jsonObject2.optString("tillnumber");
                        prefManager.settill(Integer.valueOf(mpesatill));
                        prefManager.setcompanyname(tillname);

                    } catch (JSONException | NullPointerException e) {
                        //  stopAnim();
                        //dismissDialog();
                        e.printStackTrace();
                    }

                }
                //  start=start+1000;
            }
        },  new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e(TAG,error.getMessage(),error);

            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                //   User me = AppController.getInstance().getPrefManager().getUser();
                params.put("token","none");
                return params;
            }
        };

        app.getInstance().addToRequestQueue(stringRequest,TAG);

    }
    public static synchronized app getInstance() {
        return mInstance;
    }
    public RequestQueue getRequestQueue() {
        if (mRequestQueue == null) {
            mRequestQueue = Volley.newRequestQueue(getApplicationContext());
        }

        return mRequestQueue;
    }




    //	public MyPreferenceManager getPrefManager() {
//		if (pref == null) {
//			pref = new MyPreferenceManager(this);
//		}
//
//		return pref;
//	}
    public boolean isNetworkConnected(){
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

        return cm.getActiveNetworkInfo() != null;
    }

    public <T> void addToRequestQueue(Request<T> req, String tag) {
        // set the default tag if tag is empty
        req.setTag(TextUtils.isEmpty(tag) ? TAG : tag);
        getRequestQueue().add(req);
    }

    public <T> void addToRequestQueue(Request<T> req) {
        req.setTag(TAG);
        req.setShouldCache(false);
        getRequestQueue().add(req);
    }
    public void cancelPendingRequests(Object tag) {
        if (mRequestQueue != null) {
            mRequestQueue.cancelAll(tag);
            mRequestQueue.cancelAll(TAG);
        }
    }
}
