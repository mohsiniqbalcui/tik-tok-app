package com.cybexo.socialapp.volley;

import android.content.ContentValues;
import android.content.Context;
import android.util.Log;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.ServerResponseListener;
import com.cybexo.socialapp.utils.Utils;


import org.json.JSONObject;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class GetDataFromServerVolley {

    private Context context;
    private boolean hideProgress = false;
    private ServerResponseListener responseListener;
    private boolean isError = true;
    private boolean isTimeOutError = true;
    private String thisResponse = " ";
    private String msg = " ";
    private ContentValues contentValues;
    private VolleyError volleyError;

    public GetDataFromServerVolley(Context context, String url, JSONObject jsonObject, int method, ServerResponseListener ServerResponseListener) {
        Utils.showLoger("url........> "+url);
        this.context = context;
        Utils.showLoger(jsonObject.toString());
        getData(context, url, jsonObject, method, ServerResponseListener);
    }

    // for JSONObject
    private void getData(final Context context, String url, JSONObject jsonObject, int method, ServerResponseListener responseListener)
    {
        this.responseListener = responseListener;
        if (Utils.isNetworkAvailable(context)) {
            Utils.showToast(context, context.getString(R.string.error_msg_internet));
            returnResponse();
            return;
        }

        RequestQueue queue = Volley.newRequestQueue(context);
        JsonObjectRequest req = new JsonObjectRequest(method, url, jsonObject,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            Utils.showLoger(response.toString());
                            isError = false;
                            isTimeOutError = false;
                            msg = "";
                            thisResponse = response.toString();
                            GetDataFromServerVolley.this.returnResponse();

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }, error -> {
            isError = true;
            isTimeOutError = true;
            volleyError = error;
            returnResponse();
            try {
                Utils.showLoger(error.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }) {

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("Authorization", "Bearer " + Utils.retrieveValuesFromSharedPreferences(context, Constants.USERTOKEN));
                return params;
            }
        };


        req.setRetryPolicy(new DefaultRetryPolicy(5000, 2, 1));
        req.setShouldCache(false);
        queue.getCache().clear();
        queue.add(req);
    }

    private void returnResponse() {
        if (responseListener != null) {
            try {
                Utils.showLoger("IsError " + isError + "Response " + thisResponse + " Volley Error " + volleyError);
            } catch (Exception e) {
                e.printStackTrace();
            }

            responseListener.onResponse(isTimeOutError, isError, msg, thisResponse, volleyError);
            responseListener = null;
        }
    }




//...........................................................................................................................//

    // for ContentValues
    public GetDataFromServerVolley(Context context, String url, final ContentValues contentValues, int method, ServerResponseListener ServerResponseListener) {
        this.context = context;
        getData(context, url, contentValues, method, ServerResponseListener);
    }
    private void getData(final Context context, String url, final ContentValues contentValues, int method, ServerResponseListener ServerResponseListener) {

        Utils.showLoger(url);

        this.responseListener = ServerResponseListener;
        if (Utils.isNetworkAvailable(context)) {
            Utils.showToast(context, "No Internet Connect");
            returnResponse();
            return;
        }

        this.responseListener = ServerResponseListener;
        this.contentValues = contentValues;
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest sr = new StringRequest(method, url, response -> {
            Utils.showLoger(response);
            isError = false;
            isTimeOutError = false;
            msg = "";
            thisResponse = response;
            returnResponse();
        }, (VolleyError error) -> {
            isError = true;
            isTimeOutError = true;
            volleyError = error;
            returnResponse();
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                Set<Map.Entry<String, Object>> s = contentValues.valueSet();
                Iterator itr = s.iterator();
                Utils.showLoger("ContentValue Length :: " + contentValues.size());
                while (itr.hasNext()) {
                    Map.Entry me = (Map.Entry) itr.next();
                    String key = me.getKey().toString();
                    String value = me.getValue().toString();
                    Utils.showLoger("Key:" + key + ", values:" + (String) (value == null ? null : value));
                    params.put(key, value);
                }

                return params;
            }

            @Override
            protected Response<String> parseNetworkResponse(NetworkResponse response) {
                Utils.showLoger("statusCode " + response.statusCode);
                return super.parseNetworkResponse(response);
            }

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("Authorization", "Bearer " + Utils.retrieveValuesFromSharedPreferences(context, Constants.USERTOKEN));
                return params;
            }
        };

        sr.setRetryPolicy(new DefaultRetryPolicy(5000, 2, 1));
        sr.setShouldCache(false);
        queue.getCache().clear();
        queue.add(sr);
    }



}
