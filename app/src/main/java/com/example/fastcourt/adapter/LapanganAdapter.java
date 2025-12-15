package com.example.fastcourt.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.fastcourt.DetailLapanganActivity;
import com.example.fastcourt.R;
import com.example.fastcourt.model.Lapangan;

import java.util.List;

public class LapanganAdapter extends RecyclerView.Adapter<LapanganAdapter.ViewHolder> {

    private List<Lapangan> lapanganList;

    public LapanganAdapter(List<Lapangan> lapanganList) {
        this.lapanganList = lapanganList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lapangan, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Lapangan lapangan = lapanganList.get(position);

        // Set text
        holder.tvNamaLapangan.setText(lapangan.getNama());
        holder.tvLokasi.setText(lapangan.getAlamat());
        holder.tvHarga.setText("Mulai Rp " + lapangan.getHarga_weekday());

        // Load gambar
        Glide.with(holder.itemView.getContext())
                .load(lapangan.getGambarUrl())
                .placeholder(R.drawable.placeholder_image)
                .error(R.drawable.error_image)
                .into(holder.imgLapangan);

        // Klik item → kirim data ke DetailLapanganActivity
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetailLapanganActivity.class);

            // FIX: ID yang tadinya STRING → diubah jadi INT
            intent.putExtra("id_lapangan", Integer.parseInt(lapangan.getId()));

            intent.putExtra("nama", lapangan.getNama());
            intent.putExtra("lokasi", lapangan.getAlamat());
            intent.putExtra("harga_weekday", lapangan.getHarga_weekday());
            intent.putExtra("harga_weekend", lapangan.getHarga_weekend());
            intent.putExtra("gambar", lapangan.getGambarUrl());
            intent.putExtra("fasilitas", lapangan.getFasilitas());
            intent.putExtra("jamBuka", lapangan.getJam_buka());

            v.getContext().startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return lapanganList.size();
    }

    // Untuk search/filter otomatis
    public void filterList(List<Lapangan> filteredList) {
        this.lapanganList = filteredList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNamaLapangan, tvLokasi, tvHarga;
        ImageView imgLapangan;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNamaLapangan = itemView.findViewById(R.id.tvNamaLapangan);
            tvLokasi = itemView.findViewById(R.id.tvLokasi);
            tvHarga = itemView.findViewById(R.id.tvHarga);
            imgLapangan = itemView.findViewById(R.id.imgLapangan);
        }
    }
}
