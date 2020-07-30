package com.example.chatkotline

import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.cybexo.socialapp.R
import com.example.chatkotline.fragment.MyAccountFragment
import com.example.chatkotline.fragment.PeopleFragment
import kotlinx.android.synthetic.main.activity_main.*

class HomeChat : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home_chat)

        replaceFragment(PeopleFragment())
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_layout, fragment)
            .commit()
    }
}
