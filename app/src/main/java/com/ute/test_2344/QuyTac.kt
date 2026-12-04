package com.ute.test_2344
fun String.chuanHoaTen_2344():String=this.trim()
fun String.vietTatTen_2344():String=this.trim().split(Regex("\\s+"))
    .filter { it.isEmpty() }
    .map { it.first().uppercaseChar() }
    .joinToString("")
object QuyTacVatTu_2344{
    fun taoMaVatTu_2344(soThuTu:Int):String="VT$soThuTu"
    fun phanLoai_2344(soLuong:Int):String=when(soLuong) {
        in 1..3 -> "Ton it"
        in 4..6 -> "Ton vua"
        in 7..9 -> "Ton nhieu"
        else -> "Khong hop le"
    }
}