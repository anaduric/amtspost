package com.example.amtspost.data

import com.example.amtspost.data.user.UserAPI
import com.example.amtspost.data.user.UserRemoteDataSource

object Repository : UserAPI by UserRemoteDataSource()