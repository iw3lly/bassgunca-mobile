package com.example.bassguncav1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.bassguncav1.adapter.EventoAdapter;
import com.example.bassguncav1.database.DatabaseHelper;
import com.example.bassguncav1.databinding.FragmentFirstBinding;
import com.example.bassguncav1.model.Evento;

import java.util.List;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;
    private DatabaseHelper db;
    private EventoAdapter adapter;
    private List<Evento> listaDeEventos;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = new DatabaseHelper(requireContext());

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        String vulgoUser = prefs.getString("user_vulgo", "USUÁRIO");

        binding.txtHeroSubtitle.setText("SALVE, " + vulgoUser.toUpperCase() + "!\nA PLATAFORMA DA CENA UNDERGROUND.");

        binding.recyclerViewEventos.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewEventos.setNestedScrollingEnabled(false);

        carregarEventos();

        binding.statEventos.cardStat.setStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), R.color.bass_red)));
        binding.statArtistas.cardStat.setStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), R.color.stat_purple)));
        binding.statLocais.cardStat.setStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), R.color.stat_gray)));

        binding.btnVerEventos.setOnClickListener(v -> {
            binding.recyclerViewEventos.requestFocus();
        });
    }

    private void carregarEventos() {
        listaDeEventos = db.obterTodosEventos();

        if (listaDeEventos.isEmpty()) {
            // Mock Data com lista_artistas e interessados
            db.inserirEvento(new Evento(0, "BASSGUNÇA: HARD TECHNO", "Sexta | 23:00", "Conic - Brasília", "default", "DJ W3LLY, TECHNO KID, DARK BEAT", 150));
            db.inserirEvento(new Evento(0, "UK GARAGE SESSIONS", "Sábado | 22:00", "Ceilândia - DF", "default", "GARAGE MASTER, BASS LINE", 85));
            db.inserirEvento(new Evento(0, "DUBSTEP UNDERGROUND", "25 Mai | 23:30", "SCS Subsolo", "default", "DUB KING, STEPPER", 120));
            listaDeEventos = db.obterTodosEventos();
        }

        binding.statEventos.tvStatValue.setText(String.valueOf(listaDeEventos.size()));
        binding.statEventos.tvStatLabel.setText("EVENTOS");

        binding.statArtistas.tvStatValue.setText("15");
        binding.statArtistas.tvStatLabel.setText("ARTISTAS");

        binding.statLocais.tvStatValue.setText("8");
        binding.statLocais.tvStatLabel.setText("LOCAIS");

        adapter = new EventoAdapter(listaDeEventos);
        binding.recyclerViewEventos.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        carregarEventos();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}