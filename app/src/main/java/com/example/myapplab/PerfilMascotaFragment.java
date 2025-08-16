package com.example.myapplab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PerfilMascotaFragment extends Fragment {

    private RecyclerView recyclerView;
    private ArrayList<Mascota> fotos;

    public PerfilMascotaFragment() {
        // Constructor vacío requerido
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_perfil, container, false);

        // Coincidir IDs con el XML
        ImageView ivPerfil = view.findViewById(R.id.imgPerfil);
        TextView tvNombre = view.findViewById(R.id.tvNombrePerfil);
        recyclerView = view.findViewById(R.id.rvFotosPerfil);

        // Imagen y nombre del perfil (dummy)
        ivPerfil.setImageResource(R.drawable.perfil); // Usar imagen definida en el XML
        tvNombre.setText("Ronny");

        // Configurar RecyclerView en forma de grid
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));

        // Datos ficticios
        fotos = new ArrayList<>();
        fotos.add(new Mascota(R.drawable.georgina, "Georgina", 5));
        fotos.add(new Mascota(R.drawable.maine, "Maine", 3));
        fotos.add(new Mascota(R.drawable.nor, "Nor", 8));
        fotos.add(new Mascota(R.drawable.abis, "Abis", 1));

        // Adaptador
        MascotaAdapter adapter = new MascotaAdapter(fotos);
        recyclerView.setAdapter(adapter);

        return view;
    }
}



