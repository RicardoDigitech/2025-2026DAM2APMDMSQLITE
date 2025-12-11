package ricardosornosa.a2025_2026dam2apmdmsqlite.helpers;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;

import java.sql.SQLException;

import ricardosornosa.a2025_2026dam2apmdmsqlite.models.ProductoModel;
import ricardosornosa.a2025_2026dam2apmdmsqlite.settings.Settings;

public class ProductoHelper extends OrmLiteSqliteOpenHelper {

    private Dao<ProductoModel, Integer> productoDao;

    public ProductoHelper(Context context) {
        super(context, Settings.DB_NAME, null, Settings.DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase database, ConnectionSource connectionSource) {
        try {
            TableUtils.createTable(connectionSource, ProductoModel.class);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase database, ConnectionSource connectionSource, int oldVersion, int newVersion) {
    }

    public Dao<ProductoModel, Integer> getProductoDao() throws SQLException {
        if (productoDao == null) {
            productoDao = getDao(ProductoModel.class);
        }
        return productoDao;
    }
}
