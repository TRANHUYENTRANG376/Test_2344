package com.ute.test_2344
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class VatTuAdapter (
    private val ds: List<VatTu>,
    private val onClick:(String)->Unit):RecyclerView.Adapter<VatTuAdapter.VH>(){
        class VH(v:View):
                RecyclerView.ViewHolder(v) {
                    val tv:TextView = v as TextView
        }
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH{
            val tv= TextView(parent.context)
            tv.layoutParams= ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT)
            tv.setPadding(16,16,16,16)
            return VH(tv)
        }
        override fun getItemCount():Int = ds.size
        override fun onBindViewHolder(holder:VH, position:Int) {
            val v = ds[position]
            holder.tv.text = "${v.maVatTu_2344}.${v.tenVatTu_2344}.ton dau ${v.tonDau_2344}" +
                    "\n${v.tenVietTat_2344}.${v.nhomPhanLoai_2344}"
            holder.tv.setOnClickListener {
                onClick(v.maVatTu_2344)
            }
        }
}