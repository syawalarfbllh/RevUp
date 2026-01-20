package com.example.revup

import android.app.Application
import com.example.revup.data.AppDatabase
import com.example.revup.data.MotorRepository
import com.example.revup.ui.ThemeManager

class RevUpApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { MotorRepository(database.motorDao(), database.userDao()) }
    val themeManager by lazy { ThemeManager(this) }
}