package com.awesomeapp.statuslogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.statuslogin.Viewmodel124_1
import com.awesomeapp.statuslogin.Activity124_2
import com.awesomeapp.statuslogin.Activity124_3
import com.awesomeapp.statuslogin.Fragment124_4
import com.awesomeapp.statuslogin.Repository124_5
import com.awesomeapp.sessionlogin.Api120_6
import com.awesomeapp.messagelogin.Api116_6
import com.awesomeapp.podcastcontact.Api92_6
import com.awesomeapp.mediacontact.Api96_6
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.cartlogin.Api104_6
import com.awesomeapp.statuslogin.Api124_6

@Module
@InstallIn(SingletonComponent::class)
object Module_124 {
    @Provides
    @Singleton
    fun provideRepository124_5(
        api0: Api120_6 = Api120_6(),
        api1: Api116_6 = Api116_6(),
        api2: Api92_6 = Api92_6(),
        api3: Api96_6 = Api96_6(),
        api4: Api112_6 = Api112_6(),
        api5: Api104_6 = Api104_6()
    ): Repository124_5 {
        return Repository124_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi124_6(): Api124_6 {
        return Api124_6()
    }
}