package com.sargent.custom.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class Customdialog {
    private static final String KEY_DONT_SHOW = "dont_show_dialog";
    private static final String PREFS_NAME = "sargentym_prefs";

    /* JADX WARN: Removed duplicated region for block: B:36:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0516  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void sargentym(final Activity activity) {
        int logoSize;
        Typeface fontRobotoBold;
        final Activity activity2;
        final SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, 0);
        boolean dontShow = prefs.getBoolean(KEY_DONT_SHOW, false);
        if (dontShow) {
            return;
        }
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        final LinearLayout outer = new LinearLayout(activity);
        outer.setOrientation(1);
        int outerPadding = dp(activity, 16.0f);
        outer.setPadding(outerPadding, outerPadding, outerPadding, outerPadding);
        outer.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        GradientDrawable outerBg = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#0A1A2F"), Color.parseColor("#000000")});
        outerBg.setCornerRadius(dp(activity, 26.0f));
        outerBg.setStroke(dp(activity, 1.0f), Color.parseColor("#2575FC"));
        outer.setBackground(outerBg);
        Typeface fontAudiowide = Typeface.createFromAsset(activity.getAssets(), "fonts/Audiowide-Regular.ttf");
        Typeface fontRobotoBold2 = Typeface.createFromAsset(activity.getAssets(), "fonts/Roboto-Bold.ttf");
        final Typeface fontRobotoRegular = Typeface.createFromAsset(activity.getAssets(), "fonts/Roboto-Regular.ttf");
        LinearLayout header = new LinearLayout(activity);
        header.setOrientation(0);
        header.setGravity(16);
        header.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ImageView logo = new ImageView(activity);
        int logoSize2 = dp(activity, 60.0f);
        LinearLayout.LayoutParams logoLp = new LinearLayout.LayoutParams(logoSize2, logoSize2);
        logoLp.setMargins(0, 0, dp(activity, 10.0f), 0);
        logo.setLayoutParams(logoLp);
        try {
            logoSize = logoSize2;
            try {
                InputStream is = activity.getAssets().open("image.png");
                try {
                    Bitmap bitmap = BitmapFactory.decodeStream(is);
                    logo.setImageBitmap(bitmap);
                    if (is != null) {
                        try {
                            is.close();
                        } catch (IOException e) {
                            e = e;
                            fontRobotoBold = fontRobotoBold2;
                            e.printStackTrace();
                            TextView title = new TextView(activity);
                            title.setText("sargentym Modz");
                            title.setTypeface(fontAudiowide);
                            title.setTextSize(2, 20.0f);
                            title.setTextColor(-1);
                            LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            title.setLayoutParams(titleLp);
                            TextView moreApps = new TextView(activity);
                            moreApps.setText("More Apps");
                            moreApps.setTextSize(2, 15.0f);
                            moreApps.setTypeface(Typeface.SANS_SERIF, 0);
                            moreApps.setPadding(dp(activity, 12.0f), dp(activity, 8.0f), dp(activity, 12.0f), dp(activity, 8.0f));
                            moreApps.setTextColor(-1);
                            moreApps.setTypeface(fontRobotoRegular);
                            GradientDrawable moreAppsBg = new GradientDrawable();
                            moreAppsBg.setCornerRadius(dp(activity, 12.0f));
                            moreAppsBg.setColor(Color.parseColor("#222428"));
                            moreAppsBg.setStroke(dp(activity, 1.0f), Color.parseColor("#747474"));
                            moreApps.setBackground(moreAppsBg);
                            header.addView(logo);
                            header.addView(title);
                            header.addView(moreApps);
                            outer.addView(header);
                            LinearLayout descBox = new LinearLayout(activity);
                            descBox.setOrientation(1);
                            LinearLayout.LayoutParams descLp = new LinearLayout.LayoutParams(-1, -2);
                            descLp.setMargins(0, dp(activity, 20.0f), 0, dp(activity, 16.0f));
                            descBox.setLayoutParams(descLp);
                            descBox.setPadding(dp(activity, 12.0f), dp(activity, 12.0f), dp(activity, 12.0f), dp(activity, 12.0f));
                            GradientDrawable descBg = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#0A1A2F"), Color.parseColor("#000000")});
                            descBg.setCornerRadius(dp(activity, 16.0f));
                            descBg.setStroke(dp(activity, 1.0f), Color.parseColor("#2575FC"));
                            descBox.setBackground(descBg);
                            TextView desc = new TextView(activity);
                            desc.setText("• Welcome to sargentym Modz\n• Premium features unlocked\n• Enjoy ad-free experience");
                            desc.setTextSize(2, 14.0f);
                            desc.setTypeface(fontRobotoRegular);
                            desc.setTextColor(-1);
                            desc.setLineSpacing(0.0f, 1.2f);
                            desc.setPadding(dp(activity, 6.0f), dp(activity, 6.0f), dp(activity, 6.0f), dp(activity, 6.0f));
                            descBox.addView(desc);
                            outer.addView(descBox);
                            LinearLayout actionsRow = new LinearLayout(activity);
                            actionsRow.setOrientation(0);
                            actionsRow.setGravity(16);
                            actionsRow.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                            TextView more = new TextView(activity);
                            more.setText("More");
                            more.setTypeface(fontRobotoRegular);
                            more.setTextSize(2, 15.0f);
                            more.setTextColor(-1);
                            more.setPadding(dp(activity, 12.0f), dp(activity, 8.0f), dp(activity, 12.0f), dp(activity, 8.0f));
                            GradientDrawable moreBg = new GradientDrawable();
                            moreBg.setCornerRadius(dp(activity, 12.0f));
                            moreBg.setColor(Color.parseColor("#222428"));
                            moreBg.setStroke(dp(activity, 1.0f), Color.parseColor("#747474"));
                            more.setBackground(moreBg);
                            LinearLayout.LayoutParams moreLp = new LinearLayout.LayoutParams(-2, -2);
                            moreLp.setMargins(0, 0, dp(activity, 12.0f), 0);
                            more.setLayoutParams(moreLp);
                            actionsRow.addView(more);
                            View spacer = new View(activity);
                            spacer.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
                            actionsRow.addView(spacer);
                            TextView dontShowLabel = new TextView(activity);
                            dontShowLabel.setText("Don't show again");
                            dontShowLabel.setTypeface(fontRobotoRegular);
                            dontShowLabel.setTextSize(2, 14.0f);
                            dontShowLabel.setTextColor(Color.parseColor("#E0E0E0"));
                            LinearLayout.LayoutParams labelLp = new LinearLayout.LayoutParams(-2, -2);
                            labelLp.setMargins(0, 0, dp(activity, 8.0f), 0);
                            dontShowLabel.setLayoutParams(labelLp);
                            actionsRow.addView(dontShowLabel);
                            final Switch dontShowSwitch = new Switch(activity);
                            dontShowSwitch.setChecked(dontShow);
                            actionsRow.addView(dontShowSwitch);
                            dontShowSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.sargent.custom.dialog.Customdialog$$ExternalSyntheticLambda0
                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                                    prefs.edit().putBoolean(Customdialog.KEY_DONT_SHOW, z).apply();
                                }
                            });
                            LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(-1, -2);
                            rowLp.setMargins(0, 0, 0, dp(activity, 20.0f));
                            actionsRow.setLayoutParams(rowLp);
                            outer.addView(actionsRow);
                            LinearLayout bottomRow = new LinearLayout(activity);
                            bottomRow.setOrientation(0);
                            bottomRow.setGravity(17);
                            bottomRow.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                            Button closeBtn = new Button(activity);
                            closeBtn.setText("Close");
                            closeBtn.setTypeface(fontRobotoRegular);
                            closeBtn.setAllCaps(false);
                            closeBtn.setTextSize(2, 16.0f);
                            closeBtn.setTextColor(-1);
                            LinearLayout.LayoutParams closeLp = new LinearLayout.LayoutParams(0, dp(activity, 50.0f), 1.0f);
                            closeLp.setMargins(0, 0, dp(activity, 10.0f), 0);
                            closeBtn.setLayoutParams(closeLp);
                            GradientDrawable closeBg = new GradientDrawable();
                            closeBg.setCornerRadius(dp(activity, 20.0f));
                            closeBg.setColor(Color.parseColor("#222428"));
                            closeBtn.setBackground(closeBg);
                            Button joinBtn = new Button(activity);
                            joinBtn.setText("Join Now");
                            joinBtn.setAllCaps(false);
                            joinBtn.setTypeface(fontRobotoRegular);
                            joinBtn.setTextSize(2, 16.0f);
                            joinBtn.setTextColor(-1);
                            LinearLayout.LayoutParams joinLp = new LinearLayout.LayoutParams(0, dp(activity, 50.0f), 1.0f);
                            joinBtn.setLayoutParams(joinLp);
                            GradientDrawable joinGrad = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#6A11CB"), Color.parseColor("#2575FC")});
                            joinGrad.setCornerRadius(dp(activity, 20.0f));
                            joinBtn.setBackground(joinGrad);
                            final boolean[] isDismissing = {false};
                            closeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.sargent.custom.dialog.Customdialog$$ExternalSyntheticLambda4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    Customdialog.lambda$sargentym$1(isDismissing, prefs, dontShowSwitch, outer, dialog, view);
                                }
                            });
                            final Typeface fontRobotoBold3 = fontRobotoBold;
                            joinBtn.setOnClickListener(new View.OnClickListener() { // from class: com.sargent.custom.dialog.Customdialog$$ExternalSyntheticLambda5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    Customdialog.lambda$sargentym$3(isDismissing, prefs, dontShowSwitch, outer, dialog, activity, view);
                                }
                            });
                            bottomRow.addView(closeBtn);
                            bottomRow.addView(joinBtn);
                            outer.addView(bottomRow);
                            dialog.setContentView(outer);
                            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.sargent.custom.dialog.Customdialog$$ExternalSyntheticLambda6
                                @Override // android.content.DialogInterface.OnShowListener
                                public final void onShow(DialogInterface dialogInterface) {
                                    Customdialog.animateIn(outer);
                                }
                            });
                            if (dialog.getWindow() != null) {
                            }
                            dialog.show();
                            if (dialog.getWindow() != null) {
                            }
                            more.setOnClickListener(new View.OnClickListener() { // from class: com.sargent.custom.dialog.Customdialog$$ExternalSyntheticLambda7
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    Customdialog.lambda$sargentym$7(activity2, fontRobotoBold3, fontRobotoRegular, view);
                                }
                            });
                            moreApps.setOnClickListener(new View.OnClickListener() { // from class: com.sargent.custom.dialog.Customdialog$$ExternalSyntheticLambda8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    Customdialog.lambda$sargentym$10(activity2, fontRobotoBold3, fontRobotoRegular, view);
                                }
                            });
                        }
                    }
                    fontRobotoBold = fontRobotoBold2;
                } catch (Throwable th) {
                    if (is != null) {
                        try {
                            is.close();
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                fontRobotoBold = fontRobotoBold2;
            }
        } catch (IOException e3) {
            e = e3;
            logoSize = logoSize2;
            fontRobotoBold = fontRobotoBold2;
        }
        TextView title2 = new TextView(activity);
        title2.setText("sargentym Modz");
        title2.setTypeface(fontAudiowide);
        title2.setTextSize(2, 20.0f);
        title2.setTextColor(-1);
        LinearLayout.LayoutParams titleLp2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        title2.setLayoutParams(titleLp2);
        TextView moreApps2 = new TextView(activity);
        moreApps2.setText("More Apps");
        moreApps2.setTextSize(2, 15.0f);
        moreApps2.setTypeface(Typeface.SANS_SERIF, 0);
        moreApps2.setPadding(dp(activity, 12.0f), dp(activity, 8.0f), dp(activity, 12.0f), dp(activity, 8.0f));
        moreApps2.setTextColor(-1);
        moreApps2.setTypeface(fontRobotoRegular);
        GradientDrawable moreAppsBg2 = new GradientDrawable();
        moreAppsBg2.setCornerRadius(dp(activity, 12.0f));
        moreAppsBg2.setColor(Color.parseColor("#222428"));
        moreAppsBg2.setStroke(dp(activity, 1.0f), Color.parseColor("#747474"));
        moreApps2.setBackground(moreAppsBg2);
        header.addView(logo);
        header.addView(title2);
        header.addView(moreApps2);
        outer.addView(header);
        LinearLayout descBox2 = new LinearLayout(activity);
        descBox2.setOrientation(1);
        LinearLayout.LayoutParams descLp2 = new LinearLayout.LayoutParams(-1, -2);
        descLp2.setMargins(0, dp(activity, 20.0f), 0, dp(activity, 16.0f));
        descBox2.setLayoutParams(descLp2);
        descBox2.setPadding(dp(activity, 12.0f), dp(activity, 12.0f), dp(activity, 12.0f), dp(activity, 12.0f));
        GradientDrawable descBg2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#0A1A2F"), Color.parseColor("#000000")});
        descBg2.setCornerRadius(dp(activity, 16.0f));
        descBg2.setStroke(dp(activity, 1.0f), Color.parseColor("#2575FC"));
        descBox2.setBackground(descBg2);
        TextView desc2 = new TextView(activity);
        desc2.setText("• Welcome to sargentym Modz\n• Premium features unlocked\n• Enjoy ad-free experience");
        desc2.setTextSize(2, 14.0f);
        desc2.setTypeface(fontRobotoRegular);
        desc2.setTextColor(-1);
        desc2.setLineSpacing(0.0f, 1.2f);
        desc2.setPadding(dp(activity, 6.0f), dp(activity, 6.0f), dp(activity, 6.0f), dp(activity, 6.0f));
        descBox2.addView(desc2);
        outer.addView(descBox2);
        LinearLayout actionsRow2 = new LinearLayout(activity);
        actionsRow2.setOrientation(0);
        actionsRow2.setGravity(16);
        actionsRow2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        TextView more2 = new TextView(activity);
        more2.setText("More");
        more2.setTypeface(fontRobotoRegular);
        more2.setTextSize(2, 15.0f);
        more2.setTextColor(-1);
        more2.setPadding(dp(activity, 12.0f), dp(activity, 8.0f), dp(activity, 12.0f), dp(activity, 8.0f));
        GradientDrawable moreBg2 = new GradientDrawable();
        moreBg2.setCornerRadius(dp(activity, 12.0f));
        moreBg2.setColor(Color.parseColor("#222428"));
        moreBg2.setStroke(dp(activity, 1.0f), Color.parseColor("#747474"));
        more2.setBackground(moreBg2);
        LinearLayout.LayoutParams moreLp2 = new LinearLayout.LayoutParams(-2, -2);
        moreLp2.setMargins(0, 0, dp(activity, 12.0f), 0);
        more2.setLayoutParams(moreLp2);
        actionsRow2.addView(more2);
        View spacer2 = new View(activity);
        spacer2.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        actionsRow2.addView(spacer2);
        TextView dontShowLabel2 = new TextView(activity);
        dontShowLabel2.setText("Don't show again");
        dontShowLabel2.setTypeface(fontRobotoRegular);
        
