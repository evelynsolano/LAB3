package com.example.myapplab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListaMascotasFragment extends Fragment {

    private RecyclerView recyclerView;
    private ArrayList<Mascota> mascotas;
    private MascotaAdapter adapter;

    public ListaMascotasFragment() {
        // Constructor vacío requerido
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_lista_mascotas, container, false);

        recyclerView = view.findViewById(R.id.rvMascotas);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Inicializar datos dummy
        mascotas = new ArrayList<>();
        mascotas.add(new Mascota(R.drawable.georgina, "Georgina", 5));
        mascotas.add(new Mascota(R.drawable.maine, "Maine", 3));
        mascotas.add(new Mascota(R.drawable.nor, "Nor", 7));
        mascotas.add(new Mascota(R.drawable.ragdoll, "Ragdoll", 2));

        // Adaptador y conexión al RecyclerView
        adapter = new MascotaAdapter(mascotas);
        recyclerView.setAdapter(adapter);

        return view;
    }
}


