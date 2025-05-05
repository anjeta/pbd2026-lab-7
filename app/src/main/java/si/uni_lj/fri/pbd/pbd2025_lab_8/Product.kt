package si.uni_lj.fri.pbd.pbd2025_lab_8

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
class Product {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "productId")
    var id = 0
    @ColumnInfo(name = "productName")
    var name: String? = null
    @ColumnInfo(name = "productQuantity")
    var quantity = 0

}