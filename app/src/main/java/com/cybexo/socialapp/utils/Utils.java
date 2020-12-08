package com.cybexo.socialapp.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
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

import com.android.volley.Request;
import com.bumptech.glide.Glide;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.dialog.AuthDialog;
import com.cybexo.socialapp.dialog.CommonTwoButtonDialog;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.interfaces.ProgressBarInterFace;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static android.app.ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND;
import static android.app.ActivityManager.RunningAppProcessInfo.IMPORTANCE_VISIBLE;
import static android.content.Context.ACTIVITY_SERVICE;
import static android.content.Context.INPUT_METHOD_SERVICE;


public class Utils {
    public static ProgressBarInterFace progressBarInterFace;

    public static void showToast(Context context, String msg) {
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();
    }


    public static void showToastInfo(Context context, String msg) {
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();
    }
 public static void izoToLocalTime(Context context, String msg) {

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
        InputMethodManager inputManager = (InputMethodManager) ctx.getSystemService(INPUT_METHOD_SERVICE);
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
    public static boolean isAppRunning(final Context context, final String packageName) {
        final ActivityManager activityManager = (ActivityManager) context.getSystemService(ACTIVITY_SERVICE);
        final List<ActivityManager.RunningAppProcessInfo> procInfos = activityManager.getRunningAppProcesses();
        if (procInfos != null)
        {
            for (final ActivityManager.RunningAppProcessInfo processInfo : procInfos) {
                if (processInfo.processName.equals(packageName)) {
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean isAppIsInBackground(Context context) {
        if (android.os.Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP)
        {
            ActivityManager am = (ActivityManager) context.getSystemService(ACTIVITY_SERVICE);
            ActivityManager.RunningTaskInfo foregroundTaskInfo = am.getRunningTasks(1).get(0);
            String foregroundTaskPackageName = foregroundTaskInfo.topActivity.getPackageName();

            return foregroundTaskPackageName.toLowerCase().equals(context.getPackageName().toLowerCase());
        }
        else
        {
            ActivityManager.RunningAppProcessInfo appProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(appProcessInfo);
            if (appProcessInfo.importance == IMPORTANCE_FOREGROUND || appProcessInfo.importance == IMPORTANCE_VISIBLE)
            {
                return true;
            }

            KeyguardManager km = (KeyguardManager) context.getSystemService(Context.KEYGUARD_SERVICE);
            // App is foreground, but screen is locked, so show notification
            return km.inKeyguardRestrictedInputMode();
        }
    }
    public static void changeUserOnlineStatus(Context context, int status) {
        Utils.showLoger("changeUserOnlineStatus status "+status);
        try {
            CommonApiHandler.setCommonResponse(response -> {
            });
            JSONObject object = new JSONObject();
            object.put("online", status);
            CommonApiHandler.commonResponse(context, object, AppURL.ONLINE_STATUS_URL, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
//        if (status==1){
//            try {
//                CommonApiHandler.setCommonResponse(response -> {
//                });
//                JSONObject object = new JSONObject();
//                object.put("online", status);
//                CommonApiHandler.commonResponse(context, object, AppURL.ONLINE_STATUS_URL, Request.Method.POST);
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        }else {
//            if (!isAppRunning(context,context.getPackageName())){
//                Utils.showLoger("changeUserOnlineStatus isAppRunning not ");
//
//                try {
//                    CommonApiHandler.setCommonResponse(response -> {
//                    });
//                    JSONObject object = new JSONObject();
//                    object.put("online", status);
//                    CommonApiHandler.commonResponse(context, object, AppURL.ONLINE_STATUS_URL, Request.Method.POST);
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//            }else {
//                Utils.showLoger("changeUserOnlineStatus isAppRunning yes");
//            }
//        }
//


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
            Utils.showLoger(" isUserLogin  "+ true);
        return  true;
        } else {
            Utils.showLoger(" isUserLogin  "+ false);
            return  false;
        }

    }

    public static void showAuthDialog(Context  context,boolean isFromVideoPost) {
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
    public static void loadVideoThumb(final Context mActivity, String url, ImageView imageView) {
        showLoger("loadUserProfile   url " + url);
        Glide
                .with(mActivity)
                .load(url)
                .centerCrop()
                .placeholder(R.drawable.video_placeholder_one)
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

    public static InputFilter[] isValidUserName()
    {
        InputFilter EMOJI_FILTER = new InputFilter() {
            private String blockCharacterSet = "~#^|$%&*!";

            @Override
            public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                for (int index = start; index < end; index++) {

                    int type = Character.getType(source.charAt(index));

                    if (type == Character.SURROGATE || type==Character.NON_SPACING_MARK
                            || type==Character.OTHER_SYMBOL||type==Character.CURRENCY_SYMBOL
                            ||type==Character.MATH_SYMBOL||blockCharacterSet.contains(("" + source.charAt(index)))) {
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
}
