package com.ute.test_2344
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private val ds = mutableListOf<VatTu>()
    private var demMa_2344 = 0
    private var maDangChon_2344: String? = null
    private val phienNhan_2344 = PhienNhan()
    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenVatTu: EditText
    private lateinit var edtTonDau: EditText
    private lateinit var btnKiemTra: Button
    private lateinit var rvVatTu: RecyclerView
    private lateinit var txtDangChon: TextView
    private lateinit var adapter: VatTuAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtTenVatTu = findViewById(R.id.edtTenVatTu)
        edtTonDau = findViewById(R.id.edtTonDau)
        btnKiemTra = findViewById(R.id.btnKiemTra)
        rvVatTu = findViewById(R.id.rvVatTu)
        txtDangChon = findViewById(R.id.txtDangChon)

        adapter = VatTuAdapter(ds) { ma -> chonVatTu_2344(ma) }
        rvVatTu.layoutManager = LinearLayoutManager(this)
        rvVatTu.adapter = adapter

        btnKiemTra.setOnClickListener { themVatTu_2344() }
    }

    private fun themVatTu_2344() {
        edtTenVatTu.error = null
        edtTonDau.error = null

        val ten = edtTenVatTu.text.toString().chuanHoaTen_2344()
        if (ten.length !in 2..40) {
            edtTenVatTu.error = "Ten phai dai 2-40 ky tu"
            return
        }

        val ton = edtTonDau.text.toString().trim().toIntOrNull()
        if (ton == null || ton !in 1..9) {
            edtTonDau.error = "Ton dau phai la so nguyen 1-9"
            return
        }

        demMa_2344++
        val vt = VatTu(
            QuyTacVatTu_2344.taoMaVatTu_2344(demMa_2344),
            ten,
            ton,
            ten.vietTatTen_2344(),
            QuyTacVatTu_2344.phanLoai_2344(ton)
        )
        ds.add(vt)
        adapter.notifyItemInserted(ds.size - 1)

        edtTenVatTu.text.clear()
        edtTonDau.text.clear()
    }

    private fun chonVatTu_2344(ma: String) {
        val vt = ds.first { it.maVatTu_2344 == ma }
        maDangChon_2344 = ma
        txtDangChon.text = "${vt.maVatTu_2344} · ${vt.tenVatTu_2344} · ton dau ${vt.tonDau_2344}"

        AlertDialog.Builder(this)
            .setTitle("Chi tiet vat tu")
            .setMessage(
                "Ma: ${vt.maVatTu_2344}\n" +
                        "Ten: ${vt.tenVatTu_2344}\n" +
                        "Ton dau: ${vt.tonDau_2344}\n" +
                        "Viet tat: ${vt.tenVietTat_2344}\n" +
                        "Nhom: ${vt.nhomPhanLoai_2344}"
            )
            .setPositiveButton("Dong", null)
            .show()
    }
}