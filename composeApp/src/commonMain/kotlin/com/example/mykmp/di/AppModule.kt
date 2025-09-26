import com.example.mykmp.data.UserPreferences
import com.example.mykmp.data.provideUserPreferences
import com.example.mykmp.login.data.LoginRepository
import com.example.mykmp.login.viewmodel.LoginViewModel
import com.example.mykmp.splash.viewmodel.SplashViewModel
import com.example.mykmp.viewmodel.MainViewModel
import org.koin.core.context.startKoin
import org.koin.dsl.module

val sharedViewModelModule = module {
    single { MainViewModel() }
    single<UserPreferences> { provideUserPreferences() }
    single { LoginRepository(get()) }
    factory { LoginViewModel(get()) } // factory = new instance each time
    factory { SplashViewModel(get()) } // factory = new instance each time
}

fun initKoin() = startKoin {
    modules(sharedViewModelModule)
}