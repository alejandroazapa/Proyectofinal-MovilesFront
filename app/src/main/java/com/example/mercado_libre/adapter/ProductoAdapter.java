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
import com.example.mercado_libre.model.Producto;
import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {

    private Context context;
    private List<Producto> listaProductos;

    public ProductoAdapter(Context context, List<Producto> listaProductos) {
        this.context = context;
        this.listaProductos = listaProductos;
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_producto, parent, false);
        return new ProductoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
        Producto producto = listaProductos.get(position);

        holder.txtNombre.setText(producto.getNombre());
        holder.txtPrecio.setText("S/ " + producto.getPrecioActual());

        if (producto.getImagenUrl() != null && !producto.getImagenUrl().isEmpty()) {
            Glide.with(context)
                    .load(producto.getImagenUrl())
                    .centerCrop()
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .into(holder.imgProducto);
        }

        // --- CÓDIGO NUEVO A PARTIR DE AQUÍ ---
        holder.itemView.setOnClickListener(v -> {
            // Creamos el intento de viaje a la otra pantalla
            android.content.Intent intent = new android.content.Intent(context, com.example.mercado_libre.DetalleProductoActivity.class);

            // Empacamos los datos en la mochila del intent
            intent.putExtra("id", producto.getId()); // Asumiendo que agregaste getId en tu modelo, si no, omítelo por hoy
            intent.putExtra("nombre", producto.getNombre());
            intent.putExtra("precio", producto.getPrecioActual());
            intent.putExtra("imagen", producto.getImagenUrl());
            intent.putExtra("descripcion", producto.getDescripcion());

            // Iniciamos el viaje
            context.startActivity(intent);
        });
        if (producto.isEsOferta()) {
            // Si es oferta, mostramos el descuento en verde (si tienes un TextView para eso)
            holder.txtPrecio.setText("S/ " + producto.getPrecioActual() + "  " + producto.getPorcentajeDescuento() + "% OFF");
            holder.txtPrecio.setTextColor(android.graphics.Color.parseColor("#00A650")); // Verde
        } else {
            holder.txtPrecio.setTextColor(android.graphics.Color.BLACK);
        }
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    public static class ProductoViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProducto;
        TextView txtNombre, txtPrecio;

        public ProductoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProducto = itemView.findViewById(R.id.imgProducto);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtPrecio = itemView.findViewById(R.id.txtPrecio);
        }
    }
}