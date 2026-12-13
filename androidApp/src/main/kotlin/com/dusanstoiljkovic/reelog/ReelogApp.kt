package com.dusanstoiljkovic.reelog

import android.app.Application
import com.dusanstoiljkovic.reelog.core.di.initKoin
import org.koin.android.ext.koin.androidContext

class ReelogApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@ReelogApp)
        }
    }
}