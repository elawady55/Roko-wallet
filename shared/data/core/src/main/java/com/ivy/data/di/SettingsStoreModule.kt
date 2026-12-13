package com.ivy.data.di

import com.ivy.data.datastore.DataStoreSettingsStore
import com.ivy.data.datastore.SettingsStore
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class SettingsStoreModule {
    @Binds
    abstract fun bindSettingsStore(store: DataStoreSettingsStore): SettingsStore
}
