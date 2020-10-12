package com.cybexo.socialapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.os.RemoteException;
import android.provider.ContactsContract;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.cybexo.socialapp.activity.common.BaseActivity;

import java.util.ArrayList;

public class InviteFriends extends BaseActivity implements View.OnClickListener {

    private static final int REQUEST_READ_CONTACTS = 1;
    Context context;
    ContentProviderClient mCProviderClient;

    ArrayList<String> mContactListName = null;
    ArrayList<String> mContactListNumber = null;

    private String TAG = " InviteFriends ";
    RecyclerView recyclerView;
    TextView contactContact;
    ImageView imgBack;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_invite_friends);
        intUI();

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.READ_CONTACTS) == PackageManager.PERMISSION_GRANTED) {
            mContactListName = fetchContactsCProviderClient();
        } else {
            requestPermission();
        }

        fetchContactsCProviderClient();


    }
    private void intUI() {
        initView();

    }

    private void initView() {
        imgBack = findViewById(R.id.imgBack);
        recyclerView = findViewById(R.id.recyclerView);

        initClickLIstener();
    }

    private void initClickLIstener() {
        imgBack.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                break;
        }
    }


    private void requestPermission() {
        if (ActivityCompat.shouldShowRequestPermissionRationale(this, android.Manifest.permission.READ_CONTACTS)) {
            // show UI part if you want here to show some rationale !!!
        } else {
            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.READ_CONTACTS},
                    REQUEST_READ_CONTACTS);
        }
        if (ActivityCompat.shouldShowRequestPermissionRationale(this, android.Manifest.permission.READ_CONTACTS)) {
        } else {
            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.READ_CONTACTS}, REQUEST_READ_CONTACTS);
        }
    }
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String permissions[], int[] grantResults) {
        switch (requestCode) {
            case REQUEST_READ_CONTACTS: {
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                   mContactListName = fetchContactsCProviderClient();
                } else {
                    // permission denied,Disable the
                    // functionality that depends on this permission.
                    Toast.makeText(context, "Permission is denied ", Toast.LENGTH_SHORT).show();
                }
                return;
            }
        }
    }
    private ArrayList<String> fetchContactsCProviderClient()
    {

        ContentResolver cResolver=context.getContentResolver();
        mCProviderClient = cResolver.acquireContentProviderClient(ContactsContract.Contacts.CONTENT_URI);

        try
        {
            Cursor mCursor = mCProviderClient.query(ContactsContract.Contacts.CONTENT_URI, null, null, null, null);
            if (mCursor != null && mCursor.getCount() > 0)
            {
                mContactListName = new ArrayList<String>();
                mContactListNumber = new ArrayList<String>();
                mCursor.moveToFirst();

                while (!mCursor.isLast())
                {
                    String displayName = mCursor.getString(mCursor.getColumnIndexOrThrow(ContactsContract.Contacts.DISPLAY_NAME));
                    mContactListName.add(displayName);
                    String displayNumber = mCursor.getString(mCursor.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER));
                    mContactListNumber.add(displayNumber);
                    mCursor.moveToNext();
                }
                if (mCursor.isLast())
                {
                    String displayName = mCursor.getString(mCursor.getColumnIndexOrThrow(ContactsContract.Contacts.DISPLAY_NAME));
                    mContactListName.add(displayName);
                    String displaynumber = mCursor.getString(mCursor.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER));
                    mContactListNumber.add(displaynumber);
                }
            }

            mCursor.close();
        }
        catch (RemoteException e)
        {
            e.printStackTrace();
            mContactListName = null;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            mContactListName = null;
        }

        return mContactListName;
    }


}