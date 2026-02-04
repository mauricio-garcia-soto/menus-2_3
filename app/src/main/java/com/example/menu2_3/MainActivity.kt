package com.example.menu2_3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        val viewPager: ViewPager2 = findViewById(R.id.pager)
        val tabs: TabLayout = findViewById(R.id.tabs)

        setSupportActionBar(toolbar)


        val adapter = SectionsPagerAdapter(supportFragmentManager, lifecycle)
        viewPager.adapter = adapter

        viewPager.setPageTransformer(ZoomPageTransformer())

        TabLayoutMediator(tabs, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Galería"
                1 -> "Tab 2"
                2 -> "Tab 3"
                else -> null
            }
        }.attach()
    }
}