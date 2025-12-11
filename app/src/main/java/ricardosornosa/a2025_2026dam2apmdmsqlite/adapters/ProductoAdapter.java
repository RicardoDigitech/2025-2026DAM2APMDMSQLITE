package ricardosornosa.a2025_2026dam2apmdmsqlite.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ricardosornosa.a2025_2026dam2apmdmsqlite.R;
import ricardosornosa.a2025_2026dam2apmdmsqlite.models.ProductoModel;
import ricardosornosa.a2025_2026dam2apmdmsqlite.settings.Settings;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoVH> {

    private Context context;
    private int resource;
    private List<ProductoModel> objects;

    public ProductoAdapter(Context context, int resource, List<ProductoModel> objects) {
        this.context = context;
        this.resource = resource;
        this.objects = objects;
    }

    @NonNull
    @Override
    public ProductoVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View productoView = LayoutInflater.from(context).inflate(resource, null);
        productoView.setLayoutParams(new RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        return new ProductoVH(productoView);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoVH holder, int position) {
        ProductoModel p = objects.get(position);

        holder.lblNombre.setText(p.getNombre());
        holder.lblCantidad.setText(Settings.NF.format(p.getCantidad()));
        holder.lblPrecio.setText(Settings.NFM.format(p.getPrecio()));
        holder.lblTotal.setText(Settings.NFM.format(p.getTotal()));
    }

    @Override
    public int getItemCount() {
        return objects.size();
    }

    public class ProductoVH extends RecyclerView.ViewHolder {
        private TextView lblNombre;
        private TextView lblCantidad;
        private TextView lblPrecio;
        private TextView lblTotal;

        public ProductoVH(@NonNull View itemView) {
            super(itemView);
            lblNombre = itemView.findViewById(R.id.lblNombreViewModel);
            lblCantidad = itemView.findViewById(R.id.lblCantidadViewModel);
            lblPrecio = itemView.findViewById(R.id.lblPrecioViewModel);
            lblTotal = itemView.findViewById(R.id.lblTotalViewModel);
        }
    }
}
