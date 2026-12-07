package com.example.fincare.ui.screen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fincare.data.api.RetrofitApiHelper
import com.example.fincare.data.api.RetrofitHelper
import com.example.fincare.data.db.DatabaseHelper
import com.example.fincare.data.repository.AccountRepository
import com.example.fincare.data.repository.HomeRepository
import com.example.fincare.data.repository.TransactionRepository
import com.example.fincare.ui.components.FincareBottomBar
import com.example.fincare.ui.components.bottomBarItems
import com.example.fincare.ui.screen.thread.test.ContactExploreScreen
import androidx.compose.foundation.layout.Column
import com.example.fincare.ui.accounts.AccountFormScreen
import com.example.fincare.ui.accounts.AccountsScreen
import com.example.fincare.ui.accounts.AccountsViewModel
import com.example.fincare.ui.home.HomeScreen
import com.example.fincare.ui.home.HomeViewModel
import com.example.fincare.ui.theme.FincareTheme
import com.example.fincare.ui.transaction.TransactionExploreScreen
import com.example.fincare.ui.transaction.TransactionExploreViewModel
import com.example.fincare.ui.transaction.TransactionFormScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            val context = LocalContext.current
//            val exploreViewModel: ExploreViewModel = viewModel(
//                initializer = {
//                    ExploreViewModel(
//                        accommodationRepository = AccommodationRepository(
//                            localAccommodationDataSource = DatabaseHelper.getInstance(context)
//                                .accommodationDao(),
//                            remoteAccommodationDataSource = RetrofitApiHelper.accommodationApi
//                        )
//                    )
//                }
//            )

            val homeViewModel: HomeViewModel = viewModel(
                initializer = {
                    HomeViewModel(
                        homeRepository = HomeRepository(
                            localTransactionDataSource = DatabaseHelper.getInstance(context)
                                .transactionDao(),
                            localInvestmentDataSource = DatabaseHelper.getInstance(context)
                                .investmentDao(),
                            remoteRateDataSource = RetrofitHelper().rateApi,
                        )
                    )
                }
            )

            val accountsViewModel: AccountsViewModel = viewModel(
                initializer = {
                    AccountsViewModel(
                        accountRepository = AccountRepository(
                            localAccountDataSource = DatabaseHelper.getInstance(context)
                                .accountDao(),
                            remoteAccountDataSource = RetrofitApiHelper.accountApi,
                        )
                    )
                }
            )

              val transactionViewModel: TransactionExploreViewModel = viewModel(
                  initializer = {
                      TransactionExploreViewModel(
                          transactionRepository = TransactionRepository(
                              localTransactionDataSource = DatabaseHelper.getInstance(context)
                                  .transactionDao(),
                              remoteTransactionDataSource = RetrofitApiHelper.transactionApi
                          )
                      )
                  }
              )


                    FincareApp(navController) {
                NavHost(
                    navController = navController,
                    startDestination = "signInScreen"
                ) {
                    composable("signInScreen") {
                        SignInScreen(navController)
                    }

                    composable("signUpScreen") {
                        SignUpScreen(navController)
                    }

                    composable("homeScreen") {
                        HomeScreen(navController, homeViewModel)
                    }

                    composable("investmentsScreen") {
                        InvestmentsScreen(navController)
                    }

                    composable("accountsScreen") {
                        AccountsScreen(navController, accountsViewModel)
                    }

                    composable("accountFormScreen") {
                        AccountFormScreen(navController)
                    }

                    composable("reportScreen") {
                        ReportScreen(navController)
                    }

                    composable("simulatorScreen") {
                        SimulatorScreen(navController)
                    }

                    composable("profileScreen") {
                        ProfileScreen(navController)
                    }

                    composable("transactionExploreScreen") {
                        TransactionExploreScreen(navController, transactionViewModel)
                    }

                    composable("transactionFormScreen") {
                        TransactionFormScreen(navController)
                    }

                    composable("exploreScreen") {
//                        ExploreScreen(navController)
                        ContactExploreScreen(navController)
                    }

                    composable("detailScreen")  {
//                        DetailScreen()
                            ContactFormScreen(navController)
                    }
                }
            }
        }
    }

}

fun NavController.navigateTab(route: String) {
    navigate(route) {
        popUpTo("homeScreen") { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun FincareApp(
    navController: NavHostController,
    content: @Composable () -> Unit
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = bottomBarItems.any { it.route == currentRoute }

    FincareTheme() {
        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    FincareBottomBar(
                        currentRoute = currentRoute,
                        onNavigate = { route -> navController.navigateTab(route) },
                    )
                }
            }
        ) { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
            ) {
                content()
            }
        }
    }
}

@Composable
fun ComingSoonScreen(title: String) {
    Column(Modifier.fillMaxSize()) {
        ScreenHeader(title)
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Em breve", color = Color(0xFF9A9FAD))
        }
    }
}
