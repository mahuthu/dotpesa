package com.dotpesa.app.fragments
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Switch
import androidx.fragment.app.Fragment
import com.dotpesa.app.R

class SettingsFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val v = inflater.inflate(R.layout.fragment_settings, container, false)
        val editUrl = v.findViewById<EditText>(R.id.editUrl)
        val editSender = v.findViewById<EditText>(R.id.editSmsSender)
        val editBranch = v.findViewById<EditText>(R.id.editBranchId)
        val editModem = v.findViewById<EditText>(R.id.editModemId)
        val editSync = v.findViewById<EditText>(R.id.editSyncInterval)
        val chk = v.findViewById<CheckBox>(R.id.checkEnableSenderFilter)
        val btn = v.findViewById<Button>(R.id.btnSaveSettings)
        val switchShow = v.findViewById<Switch>(R.id.switchShowToasts)
        val switchReceive = v.findViewById<Switch>(R.id.switchSmsSoundReceive)
        val switchUpload = v.findViewById<Switch>(R.id.switchSmsSoundUpload)
        val prefs = requireContext().getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        editUrl.setText(prefs.getString("server_url",""))
        editSender.setText(prefs.getString("sms_sender",""))
        editBranch.setText(prefs.getString("branch_id",""))
        editModem.setText(prefs.getString("modem_id",""))
        editSync.setText(prefs.getInt("sync_interval",20).toString())
        chk.isChecked = prefs.getBoolean("sms_sender_filter_enabled", false)
        switchShow.isChecked = prefs.getBoolean("show_toasts", true)
        switchReceive.isChecked = prefs.getBoolean("sms_sound_receive", true)
        switchUpload.isChecked = prefs.getBoolean("sms_sound_upload", true)
        btn.setOnClickListener {
            prefs.edit().putString("server_url", editUrl.text.toString())
                .putString("sms_sender", editSender.text.toString())
                .putBoolean("sms_sender_filter_enabled", chk.isChecked)
                .putString("branch_id", editBranch.text.toString())
                .putString("modem_id", editModem.text.toString())
                .putInt("sync_interval", editSync.text.toString().toIntOrNull()?:20)
                .putBoolean("show_toasts", switchShow.isChecked)
                .putBoolean("sms_sound_receive", switchReceive.isChecked)
                .putBoolean("sms_sound_upload", switchUpload.isChecked)
                .apply()
        }
        return v
    }
}
