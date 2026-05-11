package com.example.bassguncav1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bassguncav1.adapter.EventoAdapter;
import com.example.bassguncav1.database.DatabaseHelper;
import com.example.bassguncav1.databinding.FragmentFirstBinding;
import com.example.bassguncav1.model.Evento;

import java.util.List;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Encontrar o RecyclerView no nosso ficheiro XML modificado
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewEventos);

        // Dizer ao Android que a lista vai ser vertical
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // 2. Ligar o nosso "Motor" (SQLite)
        DatabaseHelper db = new DatabaseHelper(getContext());

        // 3. Gerar dados de teste (Apenas se a lista estiver vazia)
        List<Evento> listaDeEventos = db.obterTodosEventos();

        if (listaDeEventos.isEmpty()) {
            // Inserimos uns rolês de teste com a cara da nossa cena
            db.inserirEvento(new Evento(0, "BASSGUNÇA: EDIÇÃO HARD TECHNO", "Sexta | 23:00", "Conic - Brasília", 1));
            db.inserirEvento(new Evento(0, "UK GARAGE SESSIONS", "Sábado | 22:00", "Ceilândia", 1));
            db.inserirEvento(new Evento(0, "DUBSTEP UNDERGROUND", "25 Maio | 23:30", "Setor Comercial Sul", 2));

            // Atualizamos a lista depois de inserir
            listaDeEventos = db.obterTodosEventos();
        }

        // 4. Ligar a "Ponte" (Adapter) à lista de eventos
        EventoAdapter adapter = new EventoAdapter(listaDeEventos);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}