package com.dotpesa.app.ui
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.dotpesa.app.R
import com.dotpesa.app.data.entity.SmsEntity

class SmsAdapter : ListAdapter<SmsEntity, SmsAdapter.SmsViewHolder>(DIFF) {
    companion object DIFF : DiffUtil.ItemCallback<SmsEntity>() {
        override fun areItemsTheSame(oldItem: SmsEntity, newItem: SmsEntity) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: SmsEntity, newItem: SmsEntity) = oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SmsViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_sms, parent, false)
        return SmsViewHolder(view)
    }

    override fun onBindViewHolder(holder: SmsViewHolder, position: Int) { holder.bind(getItem(position)) }

    class SmsViewHolder(view: android.view.View) : RecyclerView.ViewHolder(view) {
        private val senderId: TextView = view.findViewById(R.id.senderId)
        private val messagePreview: TextView = view.findViewById(R.id.messagePreview)
        private val statusText: TextView = view.findViewById(R.id.statusText)
        fun bind(sms: SmsEntity) {
            senderId.text = sms.sender
            messagePreview.text = if (sms.message.length>60) sms.message.substring(0,60)+ "..." else sms.message
            when (sms.status) {
                "PENDING" -> { statusText.text = "Pending"; statusText.setTextColor(Color.GRAY) }
                "UPLOADED" -> { statusText.text = "Uploaded"; statusText.setTextColor(Color.GREEN) }
                "FAILED" -> { statusText.text = "Failed"; statusText.setTextColor(Color.RED) }
            }
        }
    }
}
