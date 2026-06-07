package com.leoleo.kopakash;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxInterstitialAd;

public class AdsManager {
    static MaxAdView adView;
    private static MaxInterstitialAd interstitialAdAPL;

    public static void showBanner(Activity activity) {
        if (activity.getResources().getString(R.string.bannerID_applovin) != null) {
            final LinearLayout linearLayout = (LinearLayout) activity.findViewById(R.id.banner_container);
            MaxAdView maxAdView = new MaxAdView(activity.getResources().getString(R.string.bannerID_applovin), activity);
            adView = maxAdView;
            maxAdView.setListener(new MaxAdViewAdListener() {
                /* class com.mobikash.swiftjuly.AdsManager.AnonymousClass1 */

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdClicked(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxAdViewAdListener
                public void onAdCollapsed(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayed(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxAdViewAdListener
                public void onAdExpanded(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdHidden(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoadFailed(String str, MaxError maxError) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoaded(MaxAd maxAd) {
                    linearLayout.setVisibility(View.VISIBLE);
                }
            });
            linearLayout.addView(adView);
            adView.loadAd();
        }
    }



    public static void dismissBanner(Activity activity) {
        MaxAdView maxAdView = adView;
        if (maxAdView != null) {
            maxAdView.destroy();
        }
    }

}