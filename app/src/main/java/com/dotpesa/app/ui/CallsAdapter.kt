package com.dotpesa.app.ui
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.dotpesa.app.R
import com.dotpesa.app.data.entity.CallEntity

class CallsAdapter : ListAdapter<CallEntity, CallsAdapter.CallViewHolder>(DIFF) {
    companion object DIFF : DiffUtil.ItemCallback<CallEntity>() {
        override fun areItemsTheSame(oldItem: CallEntity, newItem: CallEntity) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: CallEntity, newItem: CallEntity) = oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CallViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_call, parent, false)
        return CallViewHolder(view)
    }

    override fun onBindViewHolder(holder: CallViewHolder, position: Int) { holder.bind(getItem(position)) }

    class CallViewHolder(view: android.view.View) : RecyclerView.ViewHolder(view) {
        private val callerId: TextView = view.findViewById(R.id.callerId)
        private val callType: TextView = view.findViewById(R.id.callType)
        private val statusText: TextView = view.findViewById(R.id.statusText)
        fun bind(call: CallEntity) {
            callerId.text = call.callerId
            callType.text = call.callType
            when (call.status) {
                "PENDING" -> { statusText.text = "Pending"; statusText.setTextColor(Color.GRAY) }
                "UPLOADED" -> { statusText.text = "Uploaded"; statusText.setTextColor(Color.GREEN) }
                "FAILED" -> { statusText.text = "Failed"; statusText.setTextColor(Color.RED) }
            }
        }
    }
}
