package com.example.jetpackcomposes4

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetpackcomposes4.ui.theme.JetpackComposeS4Theme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {


    private val viewModel by viewModels<ImageViewModel>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // intent filter
        val uri = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(Intent.EXTRA_STREAM, android.net.Uri::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(Intent.EXTRA_STREAM)
        }
        viewModel.updateUri(uri)

        setContent {
            JetpackComposeS4Theme {



                val navController = rememberNavController()

                val drawState = rememberDrawerState(initialValue = DrawerValue.Closed)


                val scope = rememberCoroutineScope()
                ModalNavigationDrawer(
                    drawerState = drawState,
                    drawerContent = {
                        ModalDrawerSheet(
                            modifier = Modifier.fillMaxWidth(0.8f)
                        ) {
                            Header()
                            DrawerBody(onItemNavClick = {
                                scope.launch {
                                    drawState.close()
                                }

                                when(it.id){

                                    "Ui" -> navController.navigate(Screens.Ui.route){
                                        popUpTo(navController.graph.startDestinationId){
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                    "Android" -> navController.navigate(Screens.Android.route){
                                        popUpTo(navController.graph.startDestinationId){
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }


                                    "Topics" -> navController.navigate(Screens.Topics.route){
                                        popUpTo(navController.graph.startDestinationId){
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }


                                    "Data" -> navController.navigate(Screens.Data.route){
                                        popUpTo(navController.graph.startDestinationId){
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }

                                }
                            })
                        }
                    },

                    gesturesEnabled = drawState.isOpen,
                    content = {
                        Scaffold(

                            topBar = {
                                TopAppBar(onNavIconClicked = {
                                    scope.launch {
                                        drawState.open()
                                    }
                                })
                            },
                            bottomBar = {
                                BottomNavigationBar(navController)
                            }
                        ) { paddingValues ->
                            NavHost(
                                navController = navController,
                                startDestination = Screens.Ui.route,
                                modifier = Modifier.padding(paddingValues),
                            ) {
                                composable(Screens.Ui.route){
                                    UiScreen(
                                        navController = navController
                                    )
                                }

                                composable(Screens.Android.route){
                                    AndroidScreen()
                                }

                                composable(Screens.Topics.route){
                                    TopicsScreen()
                                }
                                composable(Screens.Data.route){
                                    DataScreen()
                                }


                                composable(Screens.LazyRowScreen.route) {
                                    LazyListScreen()
                                }

                                composable(Screens.ColumnRowScreen.route) {
                                    ColumnListScreen()
                                }

                                composable(Screens.GridRowScreen.route) {
                                    GridListScreen()
                                }
                            }

                        }
                    }
                )

                }
            }
        }

    // Activity life cycle
    override fun onStart() {
        super.onStart()
        println("onStar()")
    }

    override fun onResume() {
        super.onResume()
        println("onResume()")
    }

    // it moves in to background or it lost focus
    override fun onPause() {
        super.onPause()
        println("onPause()")
    }

    //gets invisible to the user
    override fun onStop() {
        super.onStop()
        println("onStop()")
    }

    override fun onRestart() {
        super.onRestart()
        println("onRestart()")
    }

    override fun onDestroy() {
        super.onDestroy()
        println("onDestroy()")
    }


    //intent filter


    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)

        val uri = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(Intent.EXTRA_STREAM, android.net.Uri::class.java)
        } else {
            intent.getParcelableExtra(Intent.EXTRA_STREAM)
        }

        viewModel.updateUri(uri)
    }

    }



@Composable
fun MyTabs(navController: NavController) {


    val tablist = listOf("Basic Ui", "Mid-Level UI", "Advanced Ui")

    //keeps track of which page (tab) is currently visible.
    val pagerState = rememberPagerState(

        initialPage = 0, //start on the first tab
        pageCount = {
            tablist.size //tells the pager how many pages there are.
        }
    )

    val scope = rememberCoroutineScope()

    Column {

        //Creates the row of tab buttons at the top.
        PrimaryTabRow(
            selectedTabIndex = pagerState.currentPage,

            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.primaryContainer,


        ) {

            //This goes through each tab in the list:  //index → number (0, 1, 2)  //title → text ("Home", "Profile", "Settings")
            tablist.forEachIndexed { index, title ->

                Tab(

                    //highlights the tab if it matches the current page.
                    selected = pagerState.currentPage == index,
                    onClick = {
                        scope.launch {
                            //Clicking a tab calls scrollToPage(index), which scrolls the pager to the right page.

                            pagerState.scrollToPage(index)
                        }
                    },
                  text = {
                      //shows the tab’s text.
                      Text(title)
                  }
                )
            }
        }

        //The swipeable pager that holds all tab screens.
        //shows one screen at a time and lets you swipe left/right.

        HorizontalPager(
            //connects it to the tab buttons.
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
        ) { page -> //is the index of the current page being shown.
            when(page){
              0 -> Tap1 ()
              1 -> Tap2 (navController)
              2 -> Tap3 ()
            }
        }
    }
}


@Composable
fun Tap1(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        LearnColumn()
        LearnRow()
        LearnBox()
        Counter()
        TextState()
        TextVisibilityState()
        TextFieldExample()
        ImageExample()


    }
}


@Composable
fun Tap2(navController: NavController) {


    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()

    ) {



        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            HomeScreen(navController)
            LoadImage()
            Dialog()
            TodoListCheckbox()
            Chips(
                listOf(
                    "Android",
                    "Kotlin",
                    "Compose",
                    "Retrofit",
                    "MVVM",
                    "Dagger/Hilt",
                    "Room",
                    "Coroutines",
                    "KOIN"
                )
            )
            DropDownMenu()
            BottomSheet()


        }
    }
}
@Composable
fun Tap3() {
    Column(
        modifier = Modifier
            .padding(top = 14.dp)
            .fillMaxSize()
            .fillMaxWidth(),
       horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TimePickerExample()
        Spacer(modifier = Modifier.padding(6.dp))
        DatePickerExample()

        Spacer(modifier = Modifier.padding(6.dp))
        VideoPlayer()

        Spacer(modifier = Modifier.padding(6.dp))
        AudiPlayer()
    }
}




@Preview(showSystemUi = true)
@Composable
fun GreetingPreview() {
    JetpackComposeS4Theme {
        val navController = rememberNavController()
        Column(
            modifier = Modifier
                .fillMaxSize()

        ) {
            Text()
            MyTabs(navController)
        }
    }
}