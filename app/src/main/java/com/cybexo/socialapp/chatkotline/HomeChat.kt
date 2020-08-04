package com.cybexo.socialapp.chatkotline

import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.cybexo.socialapp.R
import com.cybexo.socialapp.chatkotline.fragment.PeopleFragment

class HomeChat : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home_chat)

      //  replaceFragment(PeopleFragment())
       // replaceFragment()
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_layout, fragment)
            .commit()
    }
}
