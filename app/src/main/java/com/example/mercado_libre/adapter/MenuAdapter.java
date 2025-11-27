package com.example.mercado_libre.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mercado_libre.R;
import com.example.mercado_libre.model.OpcionMenu;
import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.MenuViewHolder> {

    private List<OpcionMenu> listaOpciones;
    private OnItemClickListener listener;

    // Interfaz para escuchar el clic
    public interface OnItemClickListener {
        void onItemClick(String titulo);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public MenuAdapter(List<OpcionMenu> listaOpciones) {
        this.listaOpciones = listaOpciones;
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_menu_horizontal, parent, false);
        return new MenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        OpcionMenu opcion = listaOpciones.get(position);
        holder.txtTitulo.setText(opcion.getTitulo());
        holder.imgIcono.setImageResource(opcion.getIcono());

        // Detectar Clic
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(opcion.getTitulo());
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaOpciones.size();
    }

    public static class MenuViewHolder extends RecyclerView.ViewHolder {
        ImageView imgIcono;
        TextView txtTitulo;

        public MenuViewHolder(@NonNull View itemView) {
            super(itemView);
            imgIcono = itemView.findViewById(R.id.imgIcono);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
        }
    }
}