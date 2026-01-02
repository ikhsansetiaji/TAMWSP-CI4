package com.example.mahasiswaapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mahasiswaapp.adapter.MahasiswaAdapter
import com.example.mahasiswaapp.api.RetrofitClient
import com.example.mahasiswaapp.model.ApiResponse
import com.example.mahasiswaapp.model.Mahasiswa
import com.google.android.material.floatingactionbutton.FloatingActionButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var rvMahasiswa: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var btnRefresh: ImageView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmpty: TextView

    private val listMahasiswa = ArrayList<Mahasiswa>()
    private lateinit var adapter: MahasiswaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        rvMahasiswa = findViewById(R.id.rvMahasiswa)
        fabAdd = findViewById(R.id.fabAdd)
        btnRefresh = findViewById(R.id.btnRefresh)
        progressBar = findViewById(R.id.progressBar)
        tvEmpty = findViewById(R.id.tvEmpty)

        // Setup RecyclerView
        rvMahasiswa.setHasFixedSize(true)
        rvMahasiswa.layoutManager = LinearLayoutManager(this)

        adapter = MahasiswaAdapter(
            listMahasiswa,
            onItemClick = { mahasiswa ->
                // Edit mahasiswa
                val intent = Intent(this, FormMahasiswaActivity::class.java)
                intent.putExtra("MODE", "EDIT")
                intent.putExtra("ID_MAHASISWA", mahasiswa.idMahasiswa)
                startActivity(intent)
            },
            onDeleteClick = { mahasiswa ->
                // Konfirmasi hapus
                showDeleteConfirmation(mahasiswa)
            }
        )

        rvMahasiswa.adapter = adapter

        // Load data
        loadData()

        // Floating Action Button - Tambah data
        fabAdd.setOnClickListener {
            val intent = Intent(this, FormMahasiswaActivity::class.java)
            intent.putExtra("MODE", "ADD")
            startActivity(intent)
        }

        // Refresh data
        btnRefresh.setOnClickListener {
            loadData()
        }
    }

    override fun onResume() {
        super.onResume()
        // Reload data setiap kali activity muncul kembali
        loadData()
    }

    private fun loadData() {
        showLoading(true)

        RetrofitClient.instance.getAllMahasiswa().enqueue(object : Callback<ArrayList<Mahasiswa>> {
            override fun onResponse(
                call: Call<ArrayList<Mahasiswa>>,
                response: Response<ArrayList<Mahasiswa>>
            ) {
                showLoading(false)

                if (response.isSuccessful) {
                    response.body()?.let { data ->
                        if (data.isEmpty()) {
                            showEmpty(true)
                        } else {
                            showEmpty(false)
                            listMahasiswa.clear()
                            listMahasiswa.addAll(data)
                            adapter.notifyDataSetChanged()
                        }
                    }
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Gagal memuat data: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                    showEmpty(true)
                }
            }

            override fun onFailure(call: Call<ArrayList<Mahasiswa>>, t: Throwable) {
                showLoading(false)
                Toast.makeText(
                    this@MainActivity,
                    "Error: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
                showEmpty(true)
            }
        })
    }

    private fun showDeleteConfirmation(mahasiswa: Mahasiswa) {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Hapus")
            .setMessage("Yakin ingin menghapus data ${mahasiswa.namaLengkap}?")
            .setPositiveButton("Hapus") { _, _ ->
                deleteMahasiswa(mahasiswa.idMahasiswa ?: 0)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun deleteMahasiswa(id: Int) {
        showLoading(true)

        RetrofitClient.instance.deleteMahasiswa(id).enqueue(object : Callback<ApiResponse> {
            override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                showLoading(false)

                if (response.isSuccessful) {
                    Toast.makeText(this@MainActivity, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                    loadData()
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Gagal menghapus data: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                showLoading(false)
                Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun showLoading(show: Boolean) {
        progressBar.visibility = if (show) View.VISIBLE else View.GONE
    }

    private fun showEmpty(show: Boolean) {
        tvEmpty.visibility = if (show) View.VISIBLE else View.GONE
        rvMahasiswa.visibility = if (show) View.GONE else View.VISIBLE
    }
}