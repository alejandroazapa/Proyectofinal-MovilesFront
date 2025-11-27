package com.example.mercado_libre.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mercado_libre.R;
import com.example.mercado_libre.model.Pedido;
import java.util.List;

public class PedidoAdapter extends RecyclerView.Adapter<PedidoAdapter.PedidoViewHolder> {

    private Context context;
    private List<Pedido> lista;

    public PedidoAdapter(Context context, List<Pedido> lista) {
        this.context = context;
        this.lista = lista;
    }

    @NonNull
    @Override
    public PedidoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_pedido, parent, false);
        return new PedidoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PedidoViewHolder holder, int position) {
        Pedido pedido = lista.get(position);
        
        // Formateo simple de datos
        holder.tvFecha.setText(pedido.getFecha().substring(0, 10)); // Solo la fecha, sin hora
        holder.tvEstado.setText(pedido.getEstado());
        holder.tvId.setText("Pedido #" + pedido.getId());
        holder.tvTotal.setText("Total: S/ " + pedido.getTotal());
    }

    @Override
    public int getItemCount() { return lista.size(); }

    public static class PedidoViewHolder extends RecyclerView.ViewHolder {
        TextView tvFecha, tvEstado, tvId, tvTotal;

        public PedidoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvFecha = itemView.findViewById(R.id.tvFechaPedido);
            tvEstado = itemView.findViewById(R.id.tvEstadoPedido);
            tvId = itemView.findViewById(R.id.tvIdPedido);
            tvTotal = itemView.findViewById(R.id.tvTotalPedido);
        }
    }
}