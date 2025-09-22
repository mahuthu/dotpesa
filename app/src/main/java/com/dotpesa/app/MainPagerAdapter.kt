package com.dotpesa.app
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.dotpesa.app.fragments.WebFragment
import com.dotpesa.app.fragments.CallsFragment
import com.dotpesa.app.fragments.SmsFragment

class MainPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount() = 3
    override fun createFragment(position: Int): Fragment = when(position) { 0->WebFragment();1->CallsFragment(); else->SmsFragment() }
}
