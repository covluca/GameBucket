package org.covluca.gamebucket.di

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.covluca.gamebucket.data.local.DB_FILE_NAME
import org.covluca.gamebucket.data.local.GameDatabase
import org.covluca.gamebucket.domain.services.AndroidSharingService
import org.covluca.gamebucket.domain.services.SharingService
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<GameDatabase> {
        val dbFile = androidContext().getDatabasePath(DB_FILE_NAME)
        Room.databaseBuilder<GameDatabase>(
            context = androidContext(),
            name = dbFile.absolutePath
        )
        .setDriver(BundledSQLiteDriver())
        .build()
    }
    single<SharingService> { AndroidSharingService(androidContext()) }
}
