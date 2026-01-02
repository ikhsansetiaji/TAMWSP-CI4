package com.example.mahasiswaapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mahasiswaapp.R
import com.example.mahasiswaapp.model.Mahasiswa

class MahasiswaAdapter(
    private val listMahasiswa: ArrayList<Mahasiswa>,
    private val onItemClick: (Mahasiswa) -> Unit,
    private val onDeleteClick: (Mahasiswa) -> Unit
) : RecyclerView.Adapter<MahasiswaAdapter.MahasiswaViewHolder>() {

    inner class MahasiswaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvNim: TextView = itemView.findViewById(R.id.tvNim)
        val tvProdi: TextView = itemView.findViewById(R.id.tvProdi)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val btnDelete: ImageView = itemView.findViewById(R.id.btnDelete)

        fun bind(mahasiswa: Mahasiswa) {
            tvNama.text = mahasiswa.namaLengkap
            tvNim.text = "NIM: ${mahasiswa.nim}"
            tvProdi.text = mahasiswa.programStudi
            tvStatus.text = mahasiswa.statusMahasiswa

            // Click listener untuk edit
            itemView.setOnClickListener {
                onItemClick(mahasiswa)
            }

            // Click listener untuk delete
            btnDelete.setOnClickListener {
                onDeleteClick(mahasiswa)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MahasiswaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mahasiswa, parent, false)
        return MahasiswaViewHolder(view)
    }

    override fun onBindViewHolder(holder: MahasiswaViewHolder, position: Int) {
        holder.bind(listMahasiswa[position])
    }

    override fun getItemCount(): Int = listMahasiswa.size

    fun updateData(newList: ArrayList<Mahasiswa>) {
        listMahasiswa.clear()
        listMahasiswa.addAll(newList)
        notifyDataSetChanged()
    }
}