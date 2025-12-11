package ricardosornosa.a2025_2026dam2apmdmsqlite;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;

import com.j256.ormlite.dao.Dao;

import java.sql.SQLException;
import java.util.ArrayList;

import ricardosornosa.a2025_2026dam2apmdmsqlite.adapters.ProductoAdapter;
import ricardosornosa.a2025_2026dam2apmdmsqlite.databinding.ActivityMainBinding;
import ricardosornosa.a2025_2026dam2apmdmsqlite.helpers.ProductoHelper;
import ricardosornosa.a2025_2026dam2apmdmsqlite.models.ProductoModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private ProductoHelper helper;
    private Dao<ProductoModel, Integer> productoDao;
    private ArrayList<ProductoModel> productoList;

    private ProductoAdapter adapter;
    private RecyclerView.LayoutManager lm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        productoList = new ArrayList<>();
        helper = new ProductoHelper(this);
        if (helper != null) {
            try {
                productoDao = helper.getProductoDao();
                productoList.addAll(productoDao.queryForAll());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        adapter = new ProductoAdapter(this, R.layout.producto_view_model, productoList);
        lm = new LinearLayoutManager(this);

        binding.contentMain.contenedorMain.setAdapter(adapter);
        binding.contentMain.contenedorMain.setLayoutManager(lm);

        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ProductoModel p = new ProductoModel(
                        "Pan", 1, 12, 12);
                try {
                    productoDao.create(p);
                    int id = productoDao.extractId(p);
                    p.setId(id);
                    productoList.add(p);
                    adapter.notifyItemInserted(productoList.size() - 1);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}