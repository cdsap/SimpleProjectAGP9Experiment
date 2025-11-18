package com.awesomeapp.contactlogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.contactlogin.Viewmodel100_1
import com.awesomeapp.contactlogin.Activity100_2
import com.awesomeapp.contactlogin.Activity100_3
import com.awesomeapp.contactlogin.Fragment100_4
import com.awesomeapp.contactlogin.Repository100_5
import com.awesomeapp.metriccontact.Api76_6
import com.awesomeapp.analyticscontact.Api72_6
import com.awesomeapp.alarmcontact.Api80_6
import com.awesomeapp.weathercontact.Api88_6
import com.awesomeapp.notificationcontact.Api68_6
import com.awesomeapp.synccontact.Api64_6
import com.awesomeapp.notecontact.Api84_6
import com.awesomeapp.contactlogin.Api100_6

@Module
@InstallIn(SingletonComponent::class)
object Module_100 {
    @Provides
    @Singleton
    fun provideRepository100_5(
        api0: Api76_6 = Api76_6(),
        api1: Api72_6 = Api72_6(),
        api2: Api80_6 = Api80_6(),
        api3: Api88_6 = Api88_6(),
        api4: Api68_6 = Api68_6(),
        api5: Api64_6 = Api64_6(),
        api6: Api84_6 = Api84_6()
    ): Repository100_5 {
        return Repository100_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi100_6(): Api100_6 {
        return Api100_6()
    }
}