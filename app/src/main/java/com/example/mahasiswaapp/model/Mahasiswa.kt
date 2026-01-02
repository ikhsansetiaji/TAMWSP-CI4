package com.example.mahasiswaapp.model

import com.google.gson.annotations.SerializedName

data class Mahasiswa(
    @SerializedName("id_mahasiswa")
    val idMahasiswa: Int? = null,

    @SerializedName("nim")
    val nim: String? = null,

    @SerializedName("nama_lengkap")
    val namaLengkap: String? = null,

    @SerializedName("jenis_kelamin")
    val jenisKelamin: String? = null,

    @SerializedName("tempat_lahir")
    val tempatLahir: String? = null,

    @SerializedName("tanggal_lahir")
    val tanggalLahir: String? = null,

    @SerializedName("program_studi")
    val programStudi: String? = null,

    @SerializedName("fakultas")
    val fakultas: String? = null,

    @SerializedName("alamat")
    val alamat: String? = null,

    @SerializedName("nomor_hp")
    val nomorHp: String? = null,

    @SerializedName("email")
    val email: String? = null,

    @SerializedName("angkatan")
    val angkatan: String? = null,

    @SerializedName("status_mahasiswa")
    val statusMahasiswa: String? = null,

    @SerializedName("created_at")
    val createdAt: String? = null,

    @SerializedName("updated_at")
    val updatedAt: String? = null
)

data class ApiResponse(
    @SerializedName("status")
    val status: Int? = null,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("data")
    val data: Any? = null
)