package com.practicaltask.meerarajpopatapp.utils

import android.graphics.Rect
import android.util.Log
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class SpaceDecoration(private val stepDp: Int) : RecyclerView.ItemDecoration() {
    override fun getItemOffsets(
        outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State
    ) {
        val pos = parent.getChildAdapterPosition(view)
        if (pos >= 0) {
            val scale = view.context.resources.displayMetrics.density
            val space = ((pos + 1) * stepDp * scale).toInt()
            Log.e("Space>>",((pos + 1) * stepDp).toString())
            outRect.top = space
        }
    }
}
