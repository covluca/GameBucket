package org.covluca.gamebucket.di

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.covluca.gamebucket.data.local.GameDatabase
import org.covluca.gamebucket.domain.services.JsSharingService
import org.covluca.gamebucket.domain.services.SharingService
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<GameDatabase> {
        Room.inMemoryDatabaseBuilder<GameDatabase>().setDriver(BundledSQLiteDriver()).build()
    }
    single<SharingService> { JsSharingService() }
}
