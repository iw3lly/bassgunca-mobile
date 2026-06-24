package com.example.bassguncav1.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.bassguncav1.R;
import com.example.bassguncav1.model.ArtistaRanking;
import java.util.List;

public class ArtistaAdapter extends RecyclerView.Adapter<ArtistaAdapter.ArtistaViewHolder> {

    private List<ArtistaRanking> lista;

    public ArtistaAdapter(List<ArtistaRanking> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ArtistaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_artista, parent, false);
        return new ArtistaViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ArtistaViewHolder holder, int position) {
        ArtistaRanking a = lista.get(position);
        holder.tvPosicao.setText("#" + (position + 1));
        holder.tvNome.setText(a.getNome());
        holder.tvHype.setText(a.getHypeTotal() + " HYPE");
        holder.tvEventos.setText(a.getTotalEventos() + " EVENTOS");
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class ArtistaViewHolder extends RecyclerView.ViewHolder {
        TextView tvPosicao, tvNome, tvHype, tvEventos;
        ArtistaViewHolder(View v) {
            super(v);
            tvPosicao = v.findViewById(R.id.tvRankingPosicao);
            tvNome = v.findViewById(R.id.tvArtistaNome);
            tvHype = v.findViewById(R.id.tvArtistaHype);
            tvEventos = v.findViewById(R.id.tvArtistaEventos);
        }
    }
}
