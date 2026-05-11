package com.example.bassguncav1.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bassguncav1.R;
import com.example.bassguncav1.model.Evento;

import java.util.List;

public class EventoAdapter extends RecyclerView.Adapter<EventoAdapter.EventoViewHolder> {

    private List<Evento> listaEventos;

    // Construtor que recebe a lista de eventos da base de dados
    public EventoAdapter(List<Evento> listaEventos) {
        this.listaEventos = listaEventos;
    }

    @NonNull
    @Override
    public EventoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Aqui dizemos qual é o ficheiro XML que vai servir de "molde" para cada cartão
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_evento, parent, false);
        return new EventoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventoViewHolder holder, int position) {
        // Aqui pegamos no evento específico daquela posição e preenchemos os textos no ecrã
        Evento evento = listaEventos.get(position);

        holder.textTitulo.setText(evento.getTitulo());
        holder.textDataHora.setText(evento.getDataHora());
        holder.textLocal.setText(evento.getLocal());
    }

    @Override
    public int getItemCount() {
        // Diz ao Android quantos cartões tem de desenhar
        return listaEventos.size();
    }

    // Esta classe interna "segura" os elementos do ecrã para o Android não ter de os procurar sempre
    public static class EventoViewHolder extends RecyclerView.ViewHolder {
        TextView textTitulo, textDataHora, textLocal;

        public EventoViewHolder(@NonNull View itemView) {
            super(itemView);
            // Ligamos as variáveis do Java aos IDs que criámos no ficheiro XML
            textTitulo = itemView.findViewById(R.id.textTituloEvento);
            textDataHora = itemView.findViewById(R.id.textDataHora);
            textLocal = itemView.findViewById(R.id.textLocal);
        }
    }
}