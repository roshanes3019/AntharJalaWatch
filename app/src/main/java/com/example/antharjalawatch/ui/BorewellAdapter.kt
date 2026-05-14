package com.example.antharjalawatch.ui

import android.graphics.Color
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.antharjalawatch.R
import com.example.antharjalawatch.data.BorewellLog
import com.example.antharjalawatch.data.WaterStress

class BorewellAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var logs: List<BorewellLog> = emptyList()

    companion object {
        private const val TYPE_ITEM = 0
        private const val TYPE_FOOTER = 1
    }

    fun submitList(newLogs: List<BorewellLog>) {
        logs = newLogs
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int {
        return if (position == logs.size) TYPE_FOOTER else TYPE_ITEM
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_ITEM) {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_card, parent, false)
            ItemViewHolder(view)
        } else {
            val view = View(parent.context)
            view.layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 300)
            FooterViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is ItemViewHolder) {
            holder.bind(logs[position])
        }
    }

    override fun getItemCount(): Int = logs.size + 1

    inner class ItemViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvVillageName: TextView = view.findViewById(R.id.tvVillageName)
        private val tvStressLevel: TextView = view.findViewById(R.id.tvStressLevel)
        private val tvDepth: TextView = view.findViewById(R.id.tvDepth)
        private val tvYield: TextView = view.findViewById(R.id.tvYield)
        private val tvYear: TextView = view.findViewById(R.id.tvYear)

        fun bind(log: BorewellLog) {
            tvVillageName.text = log.villageName
            tvStressLevel.text = log.stressLevel().label
            tvDepth.text = "${log.depthToWater.toInt()} ft"
            tvYield.text = "${log.yieldInches.toInt()} in"
            tvYear.text = log.digYear.toString()

            val stressColor = when (log.stressLevel()) {
                WaterStress.GOOD -> Color.parseColor("#4CAF50")
                WaterStress.MODERATE -> Color.parseColor("#FF9800")
                WaterStress.STRESSED -> Color.parseColor("#F44336")
                WaterStress.CRITICAL -> Color.parseColor("#B71C1C")
            }
            tvStressLevel.setBackgroundColor(stressColor)
        }
    }

    inner class FooterViewHolder(view: View) : RecyclerView.ViewHolder(view)
}
