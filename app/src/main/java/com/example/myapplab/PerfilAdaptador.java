package com.example.myapplab;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;


public class PerfilAdaptador extends RecyclerView.Adapter<PerfilAdaptador.FotoViewHolder> {

    private final List<FotoMascota> fotos;

    public PerfilAdaptador(List<FotoMascota> fotos) {
        this.fotos = fotos;
    }

    @NonNull
    @Override
    public FotoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_foto_perfil, parent, false);
        return new FotoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull FotoViewHolder holder, int position) {
        FotoMascota foto = fotos.get(position);
        holder.imgMascota.setImageResource(foto.getImagen());
        holder.tvLikes.setText(String.valueOf(foto.getLikes()));
    }

    @Override
    public int getItemCount() {
        return fotos.size();
    }

    public static class FotoViewHolder extends RecyclerView.ViewHolder {
        ImageView imgMascota;
        TextView tvLikes;

        public FotoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgMascota = itemView.findViewById(R.id.imgMascota);
            tvLikes = itemView.findViewById(R.id.tvLikes);
        }
    }
}


