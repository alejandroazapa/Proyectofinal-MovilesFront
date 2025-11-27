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
import com.example.mercado_libre.model.ItemCarrito;
import java.util.List;

public class CarritoAdapter extends RecyclerView.Adapter<CarritoAdapter.CarritoViewHolder> {

    private Context context;
    private List<ItemCarrito> items;

    public CarritoAdapter(Context context, List<ItemCarrito> items) {
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public CarritoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_carrito, parent, false);
        return new CarritoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarritoViewHolder holder, int position) {
        ItemCarrito item = items.get(position);

        holder.tvNombre.setText(item.getProductoNombre());
        holder.tvPrecio.setText("S/ " + item.getProductoPrecio());
        holder.tvCantidad.setText("Cantidad: " + item.getCantidad());

        if (item.getProductoImagen() != null) {
            Glide.with(context).load(item.getProductoImagen()).into(holder.imgProducto);
        }
        
        // Aquí podrías agregar el click listener al botón eliminar más adelante
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class CarritoViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProducto, btnEliminar;
        TextView tvNombre, tvPrecio, tvCantidad;

        public CarritoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProducto = itemView.findViewById(R.id.imgProductoCarrito);
            tvNombre = itemView.findViewById(R.id.tvNombreCarrito);
            tvPrecio = itemView.findViewById(R.id.tvPrecioCarrito);
            tvCantidad = itemView.findViewById(R.id.tvCantidadCarrito);
            btnEliminar = itemView.findViewById(R.id.btnEliminarItem);
        }
    }
}