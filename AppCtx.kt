package com.payschool.pos.util

import android.app.Application

class AppCtx : Application() {
    companion object {
        private lateinit var instance: AppCtx
        fun get(): AppCtx = instance
    }
    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}