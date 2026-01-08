package ricardosornosa.a2025_2026dam2apmdmsqlite.adapters;

import android.content.Context;
import android.content.DialogInterface;
import android.telephony.PreciseDataConnectionState;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.j256.ormlite.dao.Dao;

import java.sql.SQLException;
import java.util.List;

import ricardosornosa.a2025_2026dam2apmdmsqlite.R;
import ricardosornosa.a2025_2026dam2apmdmsqlite.helpers.ProductoHelper;
import ricardosornosa.a2025_2026dam2apmdmsqlite.models.ProductoModel;
import ricardosornosa.a2025_2026dam2apmdmsqlite.settings.Settings;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoVH> {

    private Context context;
    private int resource;
    private List<ProductoModel> objects;
    private ProductoHelper helper;
    private Dao<ProductoModel, Integer> productoDao;

    public ProductoAdapter(Context context, int resource, List<ProductoModel> objects) {
        this.context = context;
        this.resource = resource;
        this.objects = objects;
        this.helper = new ProductoHelper(context);
        if (helper != null) {
            try {
                productoDao = helper.getProductoDao();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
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

        holder.btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmarEditar(holder.getBindingAdapterPosition()).show();
            }
        });

        holder.btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmarEliminar(holder.getBindingAdapterPosition()).show();
            }
        });
    }

    private AlertDialog confirmarEliminar(int bindingAdapterPosition) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("ELIMINAR");
        builder.setCancelable(true);

        builder.setNegativeButton("CANCELAR", null);
        builder.setPositiveButton("ELIMINAR", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                try {
                    productoDao.deleteById(objects.get(bindingAdapterPosition).getId());
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                objects.remove(bindingAdapterPosition);
                notifyItemRemoved(bindingAdapterPosition);
            }
        });

        return builder.create();
    }

    private AlertDialog confirmarEditar(int bindingAdapterPosition) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("EDITAR");
        builder.setCancelable(false);

        builder.setNegativeButton("CANCELAR", null);
        builder.setPositiveButton("EDITAR", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                ProductoModel p = objects.get(bindingAdapterPosition);
                p.setNombre("Tomates");

                notifyItemChanged(bindingAdapterPosition);
                try {
                    productoDao.update(p);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        return builder.create();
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
        private ImageButton btnEditar;
        private ImageButton btnEliminar;

        public ProductoVH(@NonNull View itemView) {
            super(itemView);
            lblNombre = itemView.findViewById(R.id.lblNombreViewModel);
            lblCantidad = itemView.findViewById(R.id.lblCantidadViewModel);
            lblPrecio = itemView.findViewById(R.id.lblPrecioViewModel);
            lblTotal = itemView.findViewById(R.id.lblTotalViewModel);
            btnEditar = itemView.findViewById(R.id.btnEditarViewModel);
            btnEliminar = itemView.findViewById(R.id.btnEliminarViewModel);
        }
    }
}
