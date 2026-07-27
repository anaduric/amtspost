package com.example.amtspost.data

import android.content.Context
import com.example.amtspost.data.Repository.Configuration.context
import com.example.amtspost.data.local.LetterAPI
import com.example.amtspost.data.local.LetterLocalDataSource
import com.example.amtspost.data.remote.UserAPI
import com.example.amtspost.data.remote.UserRemoteDataSource
import kotlin.properties.Delegates

object Repository :
    UserAPI by UserRemoteDataSource(),
    LetterAPI by LetterLocalDataSource(context.filesDir) {
        object Configuration {
            var context by Delegates.notNull<Context>()
        }
    }