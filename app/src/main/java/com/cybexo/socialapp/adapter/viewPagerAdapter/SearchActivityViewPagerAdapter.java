package com.cybexo.socialapp.adapter.viewPagerAdapter;

import android.content.Context;

import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.fragments.search.HashtagsSearchFragment;
import com.cybexo.socialapp.fragments.search.SoundsSearchFragment;
import com.cybexo.socialapp.fragments.search.TopSearchFragment;
import com.cybexo.socialapp.fragments.search.UserSearchFragment;
import com.cybexo.socialapp.fragments.search.VideosSearchFragment;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.utils.Utils;


public class SearchActivityViewPagerAdapter extends FragmentPagerAdapter {

    @StringRes
    private static final int[] TAB_TITLES = new int[]{R.string.tab_text_top, R.string.tab_text_Users, R.string.tab_text_Sounds, R.string.tab_text_Videos, R.string.tab_text_Hashtags};
    private final Context mContext;

    public SearchActivityViewPagerAdapter(FragmentActivity context, FragmentManager fm) {
        super(fm);
        mContext = context;
    }

    @Override
    public Fragment getItem(int position) {
        // todo tab text size should be same
        if (position == 0) {
            return TopSearchFragment.newInstance();
        } else if ((position == 1)) {
            return UserSearchFragment.newInstance();
        } else if ((position == 2)) {
            return SoundsSearchFragment.newInstance();
        } else if ((position == 3)) {
            return VideosSearchFragment.newInstance();
        } else {
            return HashtagsSearchFragment.newInstance();
        }
    }

    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        return mContext.getResources().getString(TAB_TITLES[position]);
    }

    @Override
    public int getCount() {
        // Show 5 total pages.
        return 5;
    }
}