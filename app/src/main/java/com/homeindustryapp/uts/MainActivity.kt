package com.homeindustryapp.uts

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        
        val namaDariLogin = intent.getStringExtra("NAMA_USER")
        if (savedInstanceState == null) {
            val dashboardFragment = DashboardFragment()

            
            val bundle = Bundle()
            bundle.putString("NAMA_USER", namaDariLogin)
            dashboardFragment.arguments = bundle
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, dashboardFragment)
                .commit()
        }
    }
}