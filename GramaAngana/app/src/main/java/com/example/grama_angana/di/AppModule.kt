package com.example.grama_angana.di

import android.content.Context
import androidx.room.Room
import com.example.grama_angana.data.local.GramaAnganaDatabase
import com.example.grama_angana.data.local.dao.BookingDao
import com.example.grama_angana.data.local.dao.EventDao
import com.example.grama_angana.data.local.dao.MaintenanceDao
import com.google.ai.client.generativeai.GenerativeModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): GramaAnganaDatabase {
        return Room.databaseBuilder(
            context,
            GramaAnganaDatabase::class.java,
            "grama_angana_db"
        ).build()
    }

    @Provides
    fun provideBookingDao(db: GramaAnganaDatabase): BookingDao = db.bookingDao()

    @Provides
    fun provideEventDao(db: GramaAnganaDatabase): EventDao = db.eventDao()

    @Provides
    fun provideMaintenanceDao(db: GramaAnganaDatabase): MaintenanceDao = db.maintenanceDao()

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun provideGenerativeModel(): GenerativeModel {
        return GenerativeModel(
            modelName = "gemini-pro",
            apiKey = "YOUR_GEMINI_API_KEY" // Placeholder
        )
    }
}