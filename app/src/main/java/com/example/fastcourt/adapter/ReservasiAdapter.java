package com.example.fastcourt.adapter;

import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fastcourt.BarcodeActivity;
import com.example.fastcourt.R;
import com.example.fastcourt.model.Reservasi;

import java.util.List;

public class ReservasiAdapter extends RecyclerView.Adapter<ReservasiAdapter.ViewHolder> {

    private List<Reservasi> reservasiList;

    public ReservasiAdapter(List<Reservasi> reservasiList) {
        this.reservasiList = reservasiList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_reservasi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Reservasi r = reservasiList.get(position);

        holder.tvNama.setText("Nama Pemesan: " + r.getNama_pemesan());
        holder.tvTanggal.setText("Tanggal: " + r.getTanggal());
        holder.tvWaktu.setText("Waktu: " + r.getJam_mulai() + " - " + r.getJam_selesai());
        holder.tvTotal.setText("Total: Rp " + r.getTotal_harga());

        // STATUS
        holder.tvStatus.setText("Status: " + r.getStatus());

        switch (r.getStatus()) {
            case "Pending":
                holder.tvStatus.setTextColor(Color.parseColor("#FFC107")); // kuning
                holder.btnQr.setVisibility(View.GONE); // QR belum bisa
                break;

            case "Approved":
                holder.tvStatus.setTextColor(Color.parseColor("#4CAF50")); // hijau
                holder.btnQr.setVisibility(View.VISIBLE); // QR muncul
                break;

            case "Canceled":
                holder.tvStatus.setTextColor(Color.parseColor("#F44336")); // merah
                holder.btnQr.setVisibility(View.GONE);
                break;

            default:
                holder.tvStatus.setTextColor(Color.GRAY);
                holder.btnQr.setVisibility(View.GONE);
        }

        // Tombol QR
        holder.btnQr.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), BarcodeActivity.class);
            intent.putExtra("kode_booking", String.valueOf(r.getId_reservasi()));
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return reservasiList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvTanggal, tvWaktu, tvTotal, tvStatus;
        Button btnQr;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama = itemView.findViewById(R.id.tvNama);
            tvTanggal = itemView.findViewById(R.id.tvTanggal);
            tvWaktu = itemView.findViewById(R.id.tvWaktu);
            tvTotal = itemView.findViewById(R.id.tvTotal);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            btnQr = itemView.findViewById(R.id.btnQr);   // PENTING: harus ada di layout XML
        }
    }
}
