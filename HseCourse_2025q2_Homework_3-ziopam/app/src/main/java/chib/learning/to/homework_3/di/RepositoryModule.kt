package chib.learning.to.homework_3.di

import chib.learning.to.homework_3.repository.DebugPostRepository
import chib.learning.to.homework_3.repository.IRepository
import chib.learning.to.homework_3.repository.PostRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class RepositoryModule {

    @Binds
    @Release
    abstract fun bindReleaseRepository(
        repository: PostRepository
    ): IRepository

    @Binds
    @Debug
    abstract fun bindDebugRepository(
        repository: DebugPostRepository
    ): IRepository
}