package com.example.mercado_libre.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mercado_libre.R;
import com.example.mercado_libre.model.Ubicacion;
import java.util.List;

public class UbicacionAdapter extends RecyclerView.Adapter<UbicacionAdapter.ViewHolder> {
    private Context context;
    private List<Ubicacion> lista;

    public UbicacionAdapter(Context context, List<Ubicacion> lista) {
        this.context = context;
        this.lista = lista;
    }

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_ubicacion, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Ubicacion u = lista.get(position);
        holder.tvDireccion.setText(u.getDireccion());
        holder.tvCiudad.setText(u.getCiudad());
        holder.tvReferencia.setText(u.getReferencia());
    }

    @Override public int getItemCount() { return lista.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDireccion, tvCiudad, tvReferencia;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDireccion = itemView.findViewById(R.id.tvDireccion);
            tvCiudad = itemView.findViewById(R.id.tvCiudad);
            tvReferencia = itemView.findViewById(R.id.tvReferencia);
        }
    }
}