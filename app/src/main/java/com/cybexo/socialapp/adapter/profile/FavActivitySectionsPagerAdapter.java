package com.cybexo.socialapp.adapter.profile;

import android.content.Context;

import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.fragments.search.HashtagsSearchFragment;
import com.cybexo.socialapp.fragments.search.SoundsSearchFragment;
import com.cybexo.socialapp.fragments.search.VideosSearchFragment;

public class FavActivitySectionsPagerAdapter extends FragmentPagerAdapter {

    @StringRes
    private static final int[] TAB_TITLES = new int[]{R.string.tab_text_Videos, R.string.tab_text_Hashtags, R.string.tab_text_Sounds, R.string.tab_text_Effects};
    private final Context mContext;

    public FavActivitySectionsPagerAdapter(Context context, FragmentManager fm) {
        super(fm);
        mContext = context;
    }

    @Override
    public Fragment getItem(int position) {
// todo tab text size should be same
        if (position == 0) {
            return VideosSearchFragment.newInstance("");
        } else if ((position == 1)) {
            return HashtagsSearchFragment.newInstance("");
        } else if ((position == 2)) {
            return SoundsSearchFragment.newInstance("");
        } else {
            return VideosSearchFragment.newInstance("");
        }
    }

    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        return mContext.getResources().getString(TAB_TITLES[position]);
    }

    @Override
    public int getCount() {
        // Show 4 total pages.
        return 4;
    }
}