package com.dotpesa.app
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.dotpesa.app.fragments.WebFragment
import com.dotpesa.app.fragments.CallsFragment
import com.dotpesa.app.fragments.SmsFragment
import com.dotpesa.app.service.ForegroundSyncService

class MainActivity : AppCompatActivity() {
    private lateinit var pager: ViewPager2
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        pager = findViewById(R.id.viewPager)
        pager.adapter = MainPagerAdapter(this)
        val tabs = findViewById<TabLayout>(R.id.tabs)
        TabLayoutMediator(tabs, pager) { tab, pos -> tab.text = when(pos){0->"Web";1->"Calls";else->"SMS"} }.attach()
        val fab = findViewById<FloatingActionButton>(R.id.fabPushAll)
        fab.setOnClickListener {
            startService(Intent(this, ForegroundSyncService::class.java).apply { action = ForegroundSyncService.ACTION_PUSH_ALL_NOW })
            val prefs = getSharedPreferences("app_settings", MODE_PRIVATE)
            if (prefs.getBoolean("show_toasts", true)) Toast.makeText(this, "Pushing all calls & SMS...", Toast.LENGTH_SHORT).show()
        }
        fab.setOnLongClickListener {
            val popup = PopupMenu(this, fab)
            popup.menu.add(0,1,0,"Reload WebView")
            popup.menu.add(0,2,0,"Scan QR for Server URL")
            popup.setOnMenuItemClickListener { item: MenuItem ->
                val frag = supportFragmentManager.fragments.find { it is WebFragment } as? WebFragment
                when(item.itemId) {
                    1 -> { frag?.reloadWebView(); Toast.makeText(this,"WebView reloaded", Toast.LENGTH_SHORT).show(); true }
                    2 -> { frag?.startQrScanner(); true }
                    else -> false
                }
            }
            popup.show()
            true
        }
    }
}
