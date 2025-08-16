package com.example.myapplab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.mikhaellopez.circularimageview.CircularImageView;

public class PerfilFragment extends Fragment {

    private RecyclerView rvFotosPerfil;
    private CircularImageView imgPerfil;
    private TextView tvNombrePerfil;
    private List<FotoMascota> listaFotos;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_perfil, container, false);

        rvFotosPerfil = view.findViewById(R.id.rvFotosPerfil);
        imgPerfil = view.findViewById(R.id.imgPerfil);
        tvNombrePerfil = view.findViewById(R.id.tvNombrePerfil);

        tvNombrePerfil.setText("Ronny");
        imgPerfil.setImageResource(R.drawable.perfil); // imagen de perfil

        rvFotosPerfil.setLayoutManager(new GridLayoutManager(getContext(), 3)); // 3 columnas

        listaFotos = generarFotosDummy();
        PerfilAdaptador adaptador = new PerfilAdaptador(listaFotos);
        rvFotosPerfil.setAdapter(adaptador);

        return view;
    }

    private List<FotoMascota> generarFotosDummy() {
        List<FotoMascota> fotos = new ArrayList<>();
        fotos.add(new FotoMascota(R.drawable.abis, 5));
        fotos.add(new FotoMascota(R.drawable.arturito, 3));
        fotos.add(new FotoMascota(R.drawable.bengalí, 8));
        fotos.add(new FotoMascota(R.drawable.bomby, 2));
        fotos.add(new FotoMascota(R.drawable.curly, 10));
        fotos.add(new FotoMascota(R.drawable.georgina, 1));
        return fotos;
    }
}



