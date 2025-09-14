package chib.learning.to.homework_3.di

import android.content.Context
import chib.learning.to.homework_3.repository.IRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
object RepositorySelectorModule
{
    @Provides
    @ViewModelScoped
    fun provideRepository(
        @ApplicationContext context: Context,
        @Debug debugRepo: IRepository,
        @Release releaseRepo: IRepository
    ): IRepository{
        return if (context.applicationInfo.packageName.contains("debug")) {
            debugRepo
        } else {
            releaseRepo
        }
    }
}