package com.cybexo.socialapp.utils;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spanned;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.bumptech.glide.Glide;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.dialog.AuthDialog;
import com.cybexo.socialapp.dialog.CommonTwoButtonDialog;
import com.cybexo.socialapp.interfaces.ProgressBarInterFace;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Utils {
    public static ProgressBarInterFace progressBarInterFace;

    public static void showToast(Context context, String msg) {
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();
    }


    public static void showToastInfo(Context context, String msg) {
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();
    }


    public static void showLoger(String msg) {
        Log.d(Constants.DEBUG_KEY, msg);
    }

    public static String getDiviceId(Context context) {
        return Settings.Secure.getString(context.getContentResolver(),
                Settings.Secure.ANDROID_ID);
    }

    public static void showLogerException(String msg) {
        Log.d("CYBEXO_KEY Exception : ", msg);
    }

    public static void hideKeyboardFrom(Context ctx) {
        InputMethodManager inputManager = (InputMethodManager) ctx.getSystemService(Context.INPUT_METHOD_SERVICE);
        View v = ((Activity) ctx).getCurrentFocus();
        if (v == null)
            return;
        if (inputManager != null) {
            inputManager.hideSoftInputFromWindow(v.getWindowToken(), 0);
        }
    }

    public static void switchToFragment(FragmentActivity mActivity, Fragment toFragment) {
        String tag = toFragment.getTag();
        Log.d(Constants.DEBUG_KEY, "Previous stack Count " + mActivity.getSupportFragmentManager().getBackStackEntryCount() + " tag " + tag);
        FragmentTransaction ft = mActivity.getSupportFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.anim.fade_in, R.anim.fade_out);
        ft.addToBackStack(null).replace(R.id.container, toFragment).commit();

    }


    public static void switchToFragmentUsingAnimation(FragmentActivity mActivity, Fragment toFragment, boolean b, String animation, boolean isAdd) {
        Log.d(Constants.DEBUG_KEY, "Previous stack Count " + mActivity.getSupportFragmentManager().getBackStackEntryCount());
        FragmentTransaction tr1 = mActivity.getSupportFragmentManager().beginTransaction();
        if (b) {
            tr1.addToBackStack(null);
        }
        tr1.setCustomAnimations(R.anim.fade_in, R.anim.fade_out);
        if (isAdd) {
            tr1.add(R.id.container, toFragment);
        } else {
            tr1.replace(R.id.container, toFragment);
        }
        tr1.commitAllowingStateLoss();
    }


    public static void clearFragmentStack(FragmentActivity mActivity, boolean isAll) {
        FragmentManager fragmentManager = mActivity.getSupportFragmentManager();
        showLoger(Constants.DEBUG_KEY + " stack Count " + fragmentManager.getBackStackEntryCount());
        if (isAll) {
            for (int i = 0; i < fragmentManager.getBackStackEntryCount(); ++i) {
                fragmentManager.popBackStack();
            }
        } else {
            fragmentManager.popBackStack();
        }
    }


    public static final int getColor(Context context, int id) {
        final int version = Build.VERSION.SDK_INT;
        if (version >= 23) {
            return ContextCompat.getColor(context, id);
        } else {
            return context.getResources().getColor(id);
        }
    }


    public static void showHtmlInButton(Button button, String html) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            button.setText(Html.fromHtml(html, Html.FROM_HTML_MODE_COMPACT));
        } else {
            button.setText(Html.fromHtml(html));
        }
    }

    public static void showHtmlInTextVIew(TextView textView, String html) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            textView.setText(Html.fromHtml(html, Html.FROM_HTML_MODE_COMPACT));
        } else {
            textView.setText(Html.fromHtml(html));
        }
    }


    public static boolean isValidEmail(EditText argEditText) {
        try {
            Pattern pattern = Pattern.compile("^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
            Matcher matcher = pattern.matcher(argEditText.getText().toString().trim());
            return matcher.matches();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isUserLogin(Context context) {
        if (!Utils.retrieveValuesFromSharedPreferences(context, Constants.USERTOKEN).isEmpty()
                && !Utils.retrieveValuesFromSharedPreferences(context, Constants.USERID).isEmpty()) {
            Utils.showLoger(" isUserLogin  " + true);
            return true;
        } else {
            Utils.showLoger(" isUserLogin  " + false);
            return false;
        }

    }

    public static void showAuthDialog(Context context, boolean isFromVideoPost) {
        Constants.IS_FROM_POST = isFromVideoPost;
        AuthDialog authDialog = new AuthDialog(context);
        Window window = authDialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        authDialog.setCanceledOnTouchOutside(false);
        wlp.gravity = Gravity.BOTTOM;
        wlp.flags &= ~WindowManager.LayoutParams.FLAG_DIM_BEHIND;
        window.setAttributes(wlp);
        authDialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        authDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        authDialog.show();
    }


    public static void setProgressBarInterFace(ProgressBarInterFace interFace) {
        Utils.progressBarInterFace = interFace;
    }

    public static boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager
                = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        }
        return activeNetworkInfo == null || !activeNetworkInfo.isConnected();
    }


    public static void storeValuesInSharedPreferences(Context context, String key, String value) {
        PreferencesUtils preferences = PreferencesUtils.getInstance(context);
        preferences.putString(key, value);
    }

    public static String retrieveValuesFromSharedPreferences(Context context, String key) {
        PreferencesUtils preferences = PreferencesUtils.getInstance(context);
        String value = preferences.getString(key, "");
        showLoger("retrieveValuesFromSharedPreferences   " + value);
        return value.trim();
    }

    public static int retrieveIntValuesFromSharedPreferences(Context context, String key) {
        PreferencesUtils preferences = PreferencesUtils.getInstance(context);
        int value = preferences.getInt(key, -1);
        showLoger("retrieveValuesFromSharedPreferences   " + value);
        return value;
    }

    public static void storeIntValuesInSharedPreferences(Context context, String key, int value) {
        PreferencesUtils preferences = PreferencesUtils.getInstance(context);
        preferences.putInt(key, value);
    }

    public static void clearAppCache(Context context) {
        PreferencesUtils preferences = PreferencesUtils.getInstance(context);
        preferences.clearPreferences();
    }

    public static void loadUserProfile(final Context mActivity, String url, ImageView imageView) {
        showLoger("loadUserProfile   url " + url);
        Glide
                .with(mActivity)
                .load(url)
                .centerCrop()
                .placeholder(R.drawable.prf)
                .into(imageView);
    }

    public static void enableDisableView(View view, boolean enabled) {
        view.setEnabled(enabled);
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int idx = 0; idx < group.getChildCount(); idx++) {
                enableDisableView(group.getChildAt(idx), enabled);
            }
        }
    }

    public static void setDialogCommonProperties(CommonTwoButtonDialog commonTwoButtonDialog) {
        Window window = commonTwoButtonDialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        commonTwoButtonDialog.setCanceledOnTouchOutside(false);
        wlp.gravity = Gravity.CENTER_VERTICAL;
        wlp.flags &= ~WindowManager.LayoutParams.FLAG_DIM_BEHIND;
        window.setAttributes(wlp);
        commonTwoButtonDialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        commonTwoButtonDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        commonTwoButtonDialog.show();
    }


    public static void viewAnimate(View viewById, Techniques effect) {
        YoYo.with(effect)
                .duration(Constants.VIEW_ANIMATION_TIME)
                .repeat(0)
                .playOn(viewById);
    }

    public static InputFilter[] isValidUserName() {
        InputFilter EMOJI_FILTER = new InputFilter() {
            private String blockCharacterSet = "~#^|$%&*!";

            @Override
            public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                for (int index = start; index < end; index++) {

                    int type = Character.getType(source.charAt(index));

                    if (type == Character.SURROGATE || type == Character.NON_SPACING_MARK
                            || type == Character.OTHER_SYMBOL || type == Character.CURRENCY_SYMBOL
                            || type == Character.MATH_SYMBOL || blockCharacterSet.contains(("" + source.charAt(index)))) {
                        //Toast.makeText(get, "", Toast.LENGTH_SHORT).show();

                        return "";
                    }
                    if (!Character.isLetterOrDigit(source.charAt(index))) {
                        return "";
                    }

                }

                return null;
            }

        };
        return new InputFilter[]{EMOJI_FILTER};
    }

    public static int filterImageId(int position) {
        int imgId;
        switch (position) {
            case 0:
                imgId= R.drawable.e0;
                break;
            case 1:
                imgId= R.drawable.e1;
                break;
            case 2:
                imgId= R.drawable.e2;
                break;
            case 3:
                imgId= R.drawable.e3;
                break;
            case 4:
                imgId= R.drawable.e4;
                break;
            case 5:
                imgId= R.drawable.e5;
                break;
            case 6:
                imgId= R.drawable.e6;
                break;
            case 7:
                imgId= R.drawable.e7;
                break;
            case 8:
                imgId= R.drawable.e8;
                break;
            case 9:
                imgId= R.drawable.e9;
                break;
            case 10:
                imgId= R.drawable.e10;
                break;
            case 11:
                imgId= R.drawable.e11;
                break;
            case 12:
                imgId= R.drawable.e12;
                break;
            case 13:
                imgId= R.drawable.e13;
                break;
            case 14:
                imgId= R.drawable.e14;
                break;
            case 15:
                imgId= R.drawable.e15;
                break;
            case 16:
                imgId= R.drawable.e16;
                break;
            case 17:
                imgId= R.drawable.e17;
                break;
            case 18:
                imgId= R.drawable.e18;
                break;
            case 19:
                imgId= R.drawable.e19;
                break;
            case 20:
                imgId= R.drawable.e20;
                break;
            case 21:
                imgId= R.drawable.e21;
                break;
            case 22:
                imgId= R.drawable.e22;
                break;
            case 23:
                imgId= R.drawable.e23;
                break;
            case 24:
                imgId= R.drawable.e24;
                break;
            case 25:
                imgId= R.drawable.e25;
                break;
            case 26:
                imgId= R.drawable.e26;
                break;
            case 27:
                imgId= R.drawable.e27;
                break;
            case 28:
                imgId= R.drawable.e28;
                break;
            case 29:
                imgId= R.drawable.e29;
                break;
            case 30:
                imgId= R.drawable.e30;
                break;
            case 31:
                imgId= R.drawable.e31;
                break;
            case 32:
                imgId= R.drawable.e32;
                break;
            case 33:
                imgId= R.drawable.e33;
                break;
            case 34:
                imgId= R.drawable.e34;
                break;
            case 35:
                imgId= R.drawable.e35;
                break;
            case 36:
                imgId= R.drawable.e36;
                break;
            case 37:
                imgId= R.drawable.e37;
                break;
            case 38:
                imgId= R.drawable.e38;
                break;
            case 39:
                imgId= R.drawable.e39;
                break;
            case 40:
                imgId= R.drawable.e40;
                break;
            case 41:
                imgId= R.drawable.e41;
                break;

        }
        return 0;
    }
}
