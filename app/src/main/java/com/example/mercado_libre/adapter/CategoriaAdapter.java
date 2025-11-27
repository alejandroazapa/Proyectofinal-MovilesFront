package com.example.mercado_libre.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.mercado_libre.R;
import com.example.mercado_libre.model.Categoria;
import java.util.List;

public class CategoriaAdapter extends RecyclerView.Adapter<CategoriaAdapter.CategoriaViewHolder> {

    private Context context;
    private List<Categoria> lista;
    private OnCategoriaClickListener listener;

    public interface OnCategoriaClickListener {
        void onCategoriaClick(Categoria categoria);
    }

    public CategoriaAdapter(Context context, List<Categoria> lista, OnCategoriaClickListener listener) {
        this.context = context;
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CategoriaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_categoria, parent, false);
        return new CategoriaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoriaViewHolder holder, int position) {
        Categoria cat = lista.get(position);
        holder.tvNombre.setText(cat.getNombre());

        if (cat.getImagenUrl() != null && !cat.getImagenUrl().isEmpty()) {
            Glide.with(context).load(cat.getImagenUrl()).into(holder.imgIcono);
        }

        holder.itemView.setOnClickListener(v -> listener.onCategoriaClick(cat));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    public static class CategoriaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre;
        ImageView imgIcono;

        public CategoriaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreCategoria);
            imgIcono = itemView.findViewById(R.id.imgCategoria);
        }
    }
}