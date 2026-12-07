package com.example.fincare.data.db
import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Room
import com.example.fincare.domain.Accommodation
import com.example.fincare.domain.Account
import com.example.fincare.domain.Contact
import com.example.fincare.domain.Investment
import com.example.fincare.domain.Transaction
import com.example.fincare.domain.User

@Database(
    version = 6,
    entities = [
        Accommodation::class,
        Contact::class,
        Transaction::class,
        Investment::class,
        User::class,
        Account::class
    ]
)
abstract class DatabaseHelper : RoomDatabase() {
    abstract fun accommodationDao(): AccommodationDao

    abstract fun contactDao(): ContactDao

    abstract fun transactionDao(): TransactionDao

    abstract fun investmentDao(): InvestmentDao

    abstract fun userDao(): UserDao

    abstract fun accountDao(): AccountDao

    companion object {
        fun getInstance(context: Context): DatabaseHelper {
            return Room.databaseBuilder(
                context,
                DatabaseHelper::class.java,
                "airbnb.db"
            )
                .fallbackToDestructiveMigration(dropAllTables = true)
                .build()
        }
    }
}