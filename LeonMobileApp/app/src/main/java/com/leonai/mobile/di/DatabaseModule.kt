package com.leonai.mobile.di

import android.content.Context
import com.leonai.mobile.data.local.LeonDatabase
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
    fun provideLeonDatabase(@ApplicationContext context: Context): LeonDatabase {
        return LeonDatabase.getDatabase(context)
    }
}