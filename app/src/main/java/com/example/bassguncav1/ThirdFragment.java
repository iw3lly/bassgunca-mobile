package com.example.bassguncav1;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.bassguncav1.database.DatabaseHelper;
import com.example.bassguncav1.databinding.FragmentThirdBinding;
import com.example.bassguncav1.model.ArtistaRanking;
import com.example.bassguncav1.model.Evento;
import java.util.*;

public class ThirdFragment extends Fragment {
    private FragmentThirdBinding binding;
    private DatabaseHelper db;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentThirdBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        db = new DatabaseHelper(requireContext());
        binding.rvArtistas.setLayoutManager(new LinearLayoutManager(getContext()));

        carregarRanking();
    }

    private void carregarRanking() {
        List<Evento> eventos = db.obterTodosEventos();
        Map<String, ArtistaRanking> mapaArtistas = new HashMap<>();

        for (Evento e : eventos) {
            // Se você ainda não tem a coluna lista_artistas,
            // vamos simular usando o nome do evento por enquanto ou aguardar o upgrade do banco
            String artistasStr = e.getNome(); // Simulação: pegando o nome do evento

            String[] nomes = artistasStr.split(":"); // Supondo formato "BASSGUNÇA: DJ NOME"
            String nomeArtista = nomes.length > 1 ? nomes[1].trim() : nomes[0].trim();

            if (!mapaArtistas.containsKey(nomeArtista)) {
                mapaArtistas.put(nomeArtista, new ArtistaRanking(nomeArtista));
            }

            ArtistaRanking a = mapaArtistas.get(nomeArtista);
            a.setTotalEventos(a.getTotalEventos() + 1);
            // Hype simulado baseado na posição (igual no seu JSX)
            a.setHypeTotal(a.getHypeTotal() + (new Random().nextInt(50)));
        }

        List<ArtistaRanking> ranking = new ArrayList<>(mapaArtistas.values());
        // Ordenação por Hype (descendente)
        Collections.sort(ranking, (a, b) -> Integer.compare(b.getHypeTotal(), a.getHypeTotal()));

        // Aqui você criaria um ArtistaAdapter simples para exibir
        // binding.rvArtistas.setAdapter(new ArtistaAdapter(ranking));
    }
}