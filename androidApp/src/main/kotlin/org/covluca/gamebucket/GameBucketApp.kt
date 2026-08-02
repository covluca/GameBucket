package org.covluca.gamebucket

import android.app.Application
import org.covluca.gamebucket.di.initKoin
import org.koin.android.ext.koin.androidContext

class GameBucketApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@GameBucketApp)
        }
    }
}
