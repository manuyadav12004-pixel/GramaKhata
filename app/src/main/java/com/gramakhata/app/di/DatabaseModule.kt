package com.gramakhata.app.di

import android.content.Context
import androidx.room.Room
import com.gramakhata.app.data.local.GramaKhataDatabase
import com.gramakhata.app.data.local.dao.CustomerDao
import com.gramakhata.app.data.local.dao.TransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): GramaKhataDatabase {
        return Room.databaseBuilder(
            context,
            GramaKhataDatabase::class.java,
            "grama_khata_db"
        ).fallbackToDestructiveMigration()
            .build()
    }
    
    @Provides
    fun provideCustomerDao(database: GramaKhataDatabase): CustomerDao {
        return database.customerDao()
    }
    
    @Provides
    fun provideTransactionDao(database: GramaKhataDatabase): TransactionDao {
        return database.transactionDao()
    }
}
