package com.example.emory.data

import android.os.Parcel
import android.os.Parcelable

// Menerapkan interface Parcelable (Materi Pertemuan 3)
// Parcelable digunakan agar objek data ini dapat dikirim antar Fragment dengan aman dan cepat
data class Article(
    val id: Int,
    val title: String,
    val description: String,
    val imageResId: Int,
    val moodTag: Mood
) : Parcelable {

    // Membaca data dari Parcel untuk membuat objek baru
    // Urutan membaca harus SAMA persis dengan urutan menulis di writeToParcel
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readInt(),
        Mood.valueOf(parcel.readString() ?: Mood.CALM.name)
    )

    // Menulis data objek ke dalam Parcel
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(id)
        parcel.writeString(title)
        parcel.writeString(description)
        parcel.writeInt(imageResId)
        parcel.writeString(moodTag.name)
    }

    override fun describeContents(): Int {
        return 0
    }

    // Pembuat objek otomatis dari Android Framework
    companion object CREATOR : Parcelable.Creator<Article> {
        override fun createFromParcel(parcel: Parcel): Article {
            return Article(parcel)
        }

        override fun newArray(size: Int): Array<Article?> {
            return arrayOfNulls(size)
        }
    }
}