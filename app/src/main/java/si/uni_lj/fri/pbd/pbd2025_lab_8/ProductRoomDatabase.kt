package si.uni_lj.fri.pbd.pbd2025_lab_8

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import java.util.concurrent.Executors

@Database(entities = [Product::class], version = 1)
abstract class ProductRoomDatabase : RoomDatabase() {
    companion object {
        private var INSTANCE: ProductRoomDatabase? = null
        private const val NUMBER_OF_THREADS = 4
        val databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS)

        fun getDatabase(context: Context): ProductRoomDatabase? {
            if (INSTANCE == null) {
                synchronized(ProductRoomDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            ProductRoomDatabase::class.java,
                            "product_database"
                        ).build()
                    }
                }
            }
            return INSTANCE
        }

    }

    abstract fun productDao(): ProductDao

}