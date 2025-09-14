package chib.learning.to.homework_3.di

import android.content.Context
import android.content.SharedPreferences
import androidx.room.Room
import chib.learning.to.homework_3.room.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DBModule {
    @Provides
    fun provideDatabase(@ApplicationContext context: Context) : AppDatabase{
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_database"
        ).build()
    }

    @Provides
    fun providePostDao(database: AppDatabase) = database.Dao()

    @Provides
    fun provideSharedPreferences(@ApplicationContext context: Context) : SharedPreferences {
       return context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    }
}