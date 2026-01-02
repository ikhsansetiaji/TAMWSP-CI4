package com.example.mahasiswaapp.api

import com.example.mahasiswaapp.model.ApiResponse
import com.example.mahasiswaapp.model.Mahasiswa
import retrofit2.Call
import retrofit2.http.*

interface ApiInterface {

    // GET - Ambil semua data mahasiswa
    @GET("mahasiswa")
    fun getAllMahasiswa(): Call<ArrayList<Mahasiswa>>

    // GET - Ambil data mahasiswa berdasarkan ID
    @GET("mahasiswa/{id}")
    fun getMahasiswaById(@Path("id") id: Int): Call<Mahasiswa>

    // POST - Tambah data mahasiswa
    @FormUrlEncoded
    @POST("mahasiswa")
    fun createMahasiswa(
        @Field("nim") nim: String,
        @Field("nama_lengkap") namaLengkap: String,
        @Field("jenis_kelamin") jenisKelamin: String,
        @Field("tempat_lahir") tempatLahir: String,
        @Field("tanggal_lahir") tanggalLahir: String,
        @Field("program_studi") programStudi: String,
        @Field("fakultas") fakultas: String,
        @Field("alamat") alamat: String,
        @Field("nomor_hp") nomorHp: String,
        @Field("email") email: String,
        @Field("angkatan") angkatan: String,
        @Field("status_mahasiswa") statusMahasiswa: String
    ): Call<ApiResponse>

    // ✅ POST - Update data mahasiswa (CI4 friendly)
    @FormUrlEncoded
    @POST("mahasiswa/update/{id}")
    fun updateMahasiswa(
        @Path("id") id: Int,
        @Field("nim") nim: String,
        @Field("nama_lengkap") namaLengkap: String,
        @Field("jenis_kelamin") jenisKelamin: String,
        @Field("tempat_lahir") tempatLahir: String,
        @Field("tanggal_lahir") tanggalLahir: String,
        @Field("program_studi") programStudi: String,
        @Field("fakultas") fakultas: String,
        @Field("alamat") alamat: String,
        @Field("nomor_hp") nomorHp: String,
        @Field("email") email: String,
        @Field("angkatan") angkatan: String,
        @Field("status_mahasiswa") statusMahasiswa: String
    ): Call<ApiResponse>

    // DELETE
    @DELETE("mahasiswa/{id}")
    fun deleteMahasiswa(@Path("id") id: Int): Call<ApiResponse>
}
