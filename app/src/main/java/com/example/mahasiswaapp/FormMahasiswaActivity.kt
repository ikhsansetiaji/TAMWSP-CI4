package com.example.mahasiswaapp

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.mahasiswaapp.api.RetrofitClient
import com.example.mahasiswaapp.model.ApiResponse
import com.example.mahasiswaapp.model.Mahasiswa
import com.google.android.material.textfield.TextInputEditText
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class FormMahasiswaActivity : AppCompatActivity() {

    private lateinit var tvFormTitle: TextView
    private lateinit var etNim: TextInputEditText
    private lateinit var etNama: TextInputEditText
    private lateinit var rgJenisKelamin: RadioGroup
    private lateinit var rbLakiLaki: RadioButton
    private lateinit var rbPerempuan: RadioButton
    private lateinit var etTempatLahir: TextInputEditText
    private lateinit var etTanggalLahir: TextInputEditText
    private lateinit var etProdi: TextInputEditText
    private lateinit var etFakultas: TextInputEditText
    private lateinit var etAlamat: TextInputEditText
    private lateinit var etNomorHp: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etAngkatan: TextInputEditText
    private lateinit var spStatus: Spinner
    private lateinit var btnSimpan: Button
    private lateinit var btnBatal: Button

    private var mode = "ADD"
    private var idMahasiswa = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        // Initialize views
        initViews()

        // Setup spinner status
        setupSpinner()

        // Get mode from intent
        mode = intent.getStringExtra("MODE") ?: "ADD"
        idMahasiswa = intent.getIntExtra("ID_MAHASISWA", 0)

        // Setup form based on mode
        if (mode == "EDIT") {
            tvFormTitle.text = "Edit Data Mahasiswa"
            loadMahasiswaData(idMahasiswa)
        } else {
            tvFormTitle.text = "Tambah Data Mahasiswa"
        }

        // Date picker
        etTanggalLahir.setOnClickListener {
            showDatePicker()
        }

        // Simpan
        btnSimpan.setOnClickListener {
            if (validateInput()) {
                if (mode == "ADD") {
                    createMahasiswa()
                } else {
                    updateMahasiswa()
                }
            }
        }

        // Batal
        btnBatal.setOnClickListener {
            finish()
        }

        // Enable back button
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun initViews() {
        tvFormTitle = findViewById(R.id.tvFormTitle)
        etNim = findViewById(R.id.etNim)
        etNama = findViewById(R.id.etNama)
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin)
        rbLakiLaki = findViewById(R.id.rbLakiLaki)
        rbPerempuan = findViewById(R.id.rbPerempuan)
        etTempatLahir = findViewById(R.id.etTempatLahir)
        etTanggalLahir = findViewById(R.id.etTanggalLahir)
        etProdi = findViewById(R.id.etProdi)
        etFakultas = findViewById(R.id.etFakultas)
        etAlamat = findViewById(R.id.etAlamat)
        etNomorHp = findViewById(R.id.etNomorHp)
        etEmail = findViewById(R.id.etEmail)
        etAngkatan = findViewById(R.id.etAngkatan)
        spStatus = findViewById(R.id.spStatus)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnBatal = findViewById(R.id.btnBatal)
    }

    private fun setupSpinner() {
        val statusArray = arrayOf("Aktif", "Cuti", "Lulus", "Nonaktif")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusArray)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spStatus.adapter = adapter
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
            val date = String.format("%04d-%02d-%02d", selectedYear, selectedMonth + 1, selectedDay)
            etTanggalLahir.setText(date)
        }, year, month, day).show()
    }

    private fun validateInput(): Boolean {
        if (etNim.text.isNullOrEmpty()) {
            etNim.error = "NIM harus diisi"
            return false
        }
        if (etNama.text.isNullOrEmpty()) {
            etNama.error = "Nama harus diisi"
            return false
        }
        if (etTempatLahir.text.isNullOrEmpty()) {
            etTempatLahir.error = "Tempat lahir harus diisi"
            return false
        }
        if (etTanggalLahir.text.isNullOrEmpty()) {
            etTanggalLahir.error = "Tanggal lahir harus diisi"
            return false
        }
        if (etProdi.text.isNullOrEmpty()) {
            etProdi.error = "Program studi harus diisi"
            return false
        }
        if (etFakultas.text.isNullOrEmpty()) {
            etFakultas.error = "Fakultas harus diisi"
            return false
        }
        return true
    }

    private fun loadMahasiswaData(id: Int) {
        RetrofitClient.instance.getMahasiswaById(id).enqueue(object : Callback<Mahasiswa> {
            override fun onResponse(call: Call<Mahasiswa>, response: Response<Mahasiswa>) {
                if (response.isSuccessful) {
                    response.body()?.let { mahasiswa ->
                        populateForm(mahasiswa)
                    }
                } else {
                    Toast.makeText(
                        this@FormMahasiswaActivity,
                        "Gagal memuat data",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<Mahasiswa>, t: Throwable) {
                Toast.makeText(
                    this@FormMahasiswaActivity,
                    "Error: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun populateForm(mahasiswa: Mahasiswa) {
        etNim.setText(mahasiswa.nim)
        etNama.setText(mahasiswa.namaLengkap)

        if (mahasiswa.jenisKelamin == "Laki-laki") {
            rbLakiLaki.isChecked = true
        } else {
            rbPerempuan.isChecked = true
        }

        etTempatLahir.setText(mahasiswa.tempatLahir)
        etTanggalLahir.setText(mahasiswa.tanggalLahir)
        etProdi.setText(mahasiswa.programStudi)
        etFakultas.setText(mahasiswa.fakultas)
        etAlamat.setText(mahasiswa.alamat)
        etNomorHp.setText(mahasiswa.nomorHp)
        etEmail.setText(mahasiswa.email)
        etAngkatan.setText(mahasiswa.angkatan)

        // Set spinner status
        val statusArray = arrayOf("Aktif", "Cuti", "Lulus", "Nonaktif")
        val statusIndex = statusArray.indexOf(mahasiswa.statusMahasiswa)
        if (statusIndex >= 0) {
            spStatus.setSelection(statusIndex)
        }
    }

    private fun createMahasiswa() {
        val nim = etNim.text.toString()
        val nama = etNama.text.toString()
        val jenisKelamin = if (rbLakiLaki.isChecked) "Laki-laki" else "Perempuan"
        val tempatLahir = etTempatLahir.text.toString()
        val tanggalLahir = etTanggalLahir.text.toString()
        val prodi = etProdi.text.toString()
        val fakultas = etFakultas.text.toString()
        val alamat = etAlamat.text.toString()
        val nomorHp = etNomorHp.text.toString()
        val email = etEmail.text.toString()
        val angkatan = etAngkatan.text.toString()
        val status = spStatus.selectedItem.toString()

        RetrofitClient.instance.createMahasiswa(
            nim, nama, jenisKelamin, tempatLahir, tanggalLahir,
            prodi, fakultas, alamat, nomorHp, email, angkatan, status
        ).enqueue(object : Callback<ApiResponse> {
            override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@FormMahasiswaActivity, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@FormMahasiswaActivity, "Gagal menyimpan data: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                Toast.makeText(this@FormMahasiswaActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun updateMahasiswa() {
        val nim = etNim.text.toString()
        val nama = etNama.text.toString()
        val jenisKelamin = if (rbLakiLaki.isChecked) "Laki-laki" else "Perempuan"
        val tempatLahir = etTempatLahir.text.toString()
        val tanggalLahir = etTanggalLahir.text.toString()
        val prodi = etProdi.text.toString()
        val fakultas = etFakultas.text.toString()
        val alamat = etAlamat.text.toString()
        val nomorHp = etNomorHp.text.toString()
        val email = etEmail.text.toString()
        val angkatan = etAngkatan.text.toString()
        val status = spStatus.selectedItem.toString()

        RetrofitClient.instance.updateMahasiswa(
            idMahasiswa, nim, nama, jenisKelamin, tempatLahir, tanggalLahir,
            prodi, fakultas, alamat, nomorHp, email, angkatan, status
        ).enqueue(object : Callback<ApiResponse> {
            override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@FormMahasiswaActivity, "Data berhasil diupdate", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@FormMahasiswaActivity, "Gagal mengupdate data: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                Toast.makeText(this@FormMahasiswaActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}