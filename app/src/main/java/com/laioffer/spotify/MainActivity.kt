package com.laioffer.spotify

import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.darkColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat.CarExtender
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.NavigationUI
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.laioffer.spotify.database.DatabaseDao
import com.laioffer.spotify.datamodel.Album
import com.laioffer.spotify.datamodel.Section
import com.laioffer.spotify.network.NetworkApi
import com.laioffer.spotify.network.NetworkModule
import com.laioffer.spotify.player.PlayerBar
import com.laioffer.spotify.player.PlayerViewModel
import com.laioffer.spotify.repository.HomeRepository
import com.laioffer.spotify.ui.theme.SpotifyTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Call
import javax.inject.Inject


// customized extend AppCompatActivity
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    //private val TAG = "lifecycle"
    @Inject
    lateinit var car1: Car
    @Inject
    lateinit var car2: Car
    @Inject
    lateinit var api: NetworkApi
    @Inject
    lateinit var homeRepository: HomeRepository
    @Inject
    lateinit var databaseDao: DatabaseDao
    @Inject
    lateinit var player: ExoPlayer
    private val playerViewModel: PlayerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //Log.d(TAG, "onCreate")
//        setContent {
//            SpotifyTheme {
//                // A surface container using the 'background' color from the theme
//                Surface(
//                    modifier = Modifier.fillMaxSize(),
//                    color = MaterialTheme.colors.background
//                ) {
////                    var name by remember { mutableStateOf("") }
////                    HelloContentStateless(name) { name = it }
//                    AlbumCover()
//                }
//            }
//        }
        setContentView(R.layout.activity_main)



        // navHost, navController
        // using navController to change the fragment in navHost

        val navHostFragment =supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        val navController = navHostFragment.findNavController()//navController
        navController.setGraph(R.navigation.nav_graph)

        val navView = findViewById<BottomNavigationView>(R.id.nav_view)
        NavigationUI.setupWithNavController(navView, navController)

        // https://stackoverflow.com/questions/70703505/navigationui-not-working-correctly-with-bottom-navigation-view-implementation
        navView.setOnItemSelectedListener{
            NavigationUI.onNavDestinationSelected(it, navController)
            navController.popBackStack(it.itemId, inclusive = false)
            true
        }
        val playerBar = findViewById<ComposeView>(R.id.player_bar)
        playerBar.apply {
            setContent {
                MaterialTheme(colors = darkColors()) {
                    PlayerBar(
                        playerViewModel
                    )
                }
            }
        }

        // Test Retrofit
//        val retrofit = NetworkModule.provideRetrofit()
//        val api: NetworkApi = retrofit.create(NetworkApi::class.java)
        val responseCall = api.getHomeFeed()

        GlobalScope.launch(Dispatchers.IO) {
            val response = responseCall.execute()
            val sections = response.body()
            Log.d("Network", sections.toString())
        }
        // remember it runs everytime you start the app
//        lifecycleScope.launch {
//            withContext(Dispatchers.IO) {
//                val album = Album(
//                    id = 1,
//                    name =  "Hexagonal",
//                    year = "2008",
//                    cover = "https://upload.wikimedia.org/wikipedia/en/6/6d/Leessang-Hexagonal_%28cover%29.jpg",
//                    artists = "Lesssang",
//                    description = "Leessang (Korean: 리쌍) was a South Korean hip hop duo, composed of Kang Hee-gun (Gary or Garie) and Gil Seong-joon (Gil)"
//                )
//                databaseDao.favoriteAlbum(album)
//            }
//        }

    }

//    override fun onStart() {
//        super.onStart()
//        Log.d(TAG, "We are at onStart()")
//    }
//
//    override fun onResume() {
//        super.onResume()
//        Log.d(TAG, "We are at onResume()")
//    }
//
//    override fun onPause() {
//        super.onPause()
//        Log.d(TAG, "We are at onPause()")
//    }
//
//    override fun onStop() {
//        super.onStop()
//        Log.d(TAG, "We are at onStop()")
//    }
//
//    override fun onDestroy() {
//        Log.d(TAG, "We are at onDestroy()")
//        super.onDestroy()
//    }
}
@Composable
private fun LoadingSection(text: String) {
    Row(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = text,
            style = MaterialTheme.typography.body2,
            color = Color.White
        )
    }
}

// @Composable == react Component
//@Composable
//fun Greeting(name: String) {
//    // react: return { jsx }
//    Column (
//        modifier = Modifier
//            .fillMaxWidth()
//            .wrapContentHeight()
//            .padding(24.dp)
//            .background(Color.Green)
//    ) {
//        Text(text = "Hello")
//        Text(text = "$name!")
//    }
//}
//
//@Composable
//fun ArtistCardBox() {
//    Box {
//        Text("Alfred Sisley")
//        Text("3 minutes ago")
//    }
//}
//
//@Composable
//fun ArtistCardRow() {
//    Row {
//        Text("Alfred Sisley")
//        Text("3 minutes ago")
//    }
//}
//
//@Composable
//fun ArtistCardColumn() {
//    Column {
//        Text("Alfred Sisley")
//        Text("3 minutes ago")
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun DefaultPreview() {
//    SpotifyTheme {
//        Surface {
//            Greeting("Android")
//        }
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewArtistCardBox() {
//    SpotifyTheme {
//        Surface {
//            ArtistCardBox()
//        }
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewArtistCardColumn() {
//    SpotifyTheme {
//        Surface {
//            ArtistCardColumn()
//        }
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewArtistCardRow() {
//    SpotifyTheme {
//        Surface {
//            ArtistCardRow()
//        }
//    }
//}
//@Composable
//fun ArtistColumn() {
//    Column {
//        Text("Alfred Sisley")
//        Text("3 minutes ago")
//    }
//}
//
//@Preview
//@Composable
//fun PreviewArtistColumn() {
//    SpotifyTheme {
//        Surface {
//            ArtistColumn()
//        }
//    }
//}
//
//@Composable
//fun ArtistRow() {
//    Row {
//        Text("Alfred Sisley")
//        Text("3 minutes ago")
//    }
//}
//
//@Preview
//@Composable
//fun PreviewArtistRow() {
//    SpotifyTheme {
//        Surface {
//            ArtistRow()
//        }
//    }
//}
//
//@Composable
//fun ArtistBox() {
//    Box {
//        Text("Alfred Sisley")
//        Text("3 minutes ago")
//    }
//}
//
//@Preview
//@Composable
//fun PreviewArtistBox() {
//    SpotifyTheme {
//        Surface {
//            ArtistBox()
//        }
//    }
//}


//@Composable
//fun Greeting(name: String) {
//    Column(
//        modifier =
//        Modifier
//            .fillMaxWidth()
//            .wrapContentHeight()
//            .padding(24.dp)
//            .background(Color.Yellow)
//    ) {
//        Text(text = "Hello, ")
//        Text(text = "$name!")
//    }
//}
//@Preview(showBackground = true)
//@Composable
//fun DefaultPreview() {
//    SpotifyTheme {
//        Surface {
//            Greeting("Android")
//        }
//    }
//}

//@Composable
//private fun HelloContent() {
//    Column(modifier = Modifier.padding(16.dp)) {
//        Text(
//            text = "Hello!",
//            modifier = Modifier.padding(bottom = 8.dp),
//            style = MaterialTheme.typography.body2
//        )
//        OutlinedTextField(
//            value = "",
//            onValueChange = { },
//            label = { Text("Name") }
//        )
//    }
//}
//@Composable
//fun HelloContent(name: String, onNameChange: (String) -> Unit) {
//    Column {
//        if (name.isNotEmpty()) {
//            Text(
//                text = "Hello",
//                modifier = Modifier.padding(bottom = 16.dp),
//                style = MaterialTheme.typography.body2
//            )
//        }
//        TextField(
//            value = name,
//            onValueChange = onNameChange,
//            label = {
//                Text("Name")
//            }
//        )
//    }
//}


// side-effect
//@Composable
//private fun HelloContentWithState() {
//    // var name = ""
//    var name by remember { mutableStateOf("") }
//    Column(modifier = Modifier.padding(16.dp)) {
//        if (name.isNotEmpty()) {
//            Text(
//                text = "Hello!",
//                modifier = Modifier.padding(bottom = 8.dp),
//                style = MaterialTheme.typography.body2
//            )
//        }
//        OutlinedTextField(
//            value = name,
//            onValueChange = { name = it },
//            label = { Text("Name") }
//        )
//    }
//}
//@Composable
//private fun HelloContentStateless(name: String, onNameChange: (String) -> Unit) {
//    // var name = ""
////    var name by remember { mutableStateOf("") }
//    Column(modifier = Modifier.padding(16.dp)) {
//        if (name.isNotEmpty()) {
//            Text(
//                text = "Hello! $name",
//                modifier = Modifier.padding(bottom = 8.dp),
//                style = MaterialTheme.typography.body2
//            )
//        }
//        OutlinedTextField(
//            value = name,
//            onValueChange = onNameChange,
//            label = { Text("Name") }
//        )
//    }
//}
//@Preview(showBackground = true)
//@Composable
//fun PreviewHelloContent() {
//    SpotifyTheme {
//        Surface {
//            var name by remember { mutableStateOf("") }
//            HelloContent(name) {
//                name = it
//            }
//        }
//    }
//}

@Composable
private fun AlbumCover(){
    Column{
        Box(modifier = Modifier.size(160.dp)){
            AsyncImage(
                modifier = Modifier.fillMaxSize(),
                model = ImageRequest.Builder(LocalContext.current)
                    .data("https://upload.wikimedia.org/wikipedia/en/d/d1/Stillfantasy.jpg")
                    .addHeader("User-Agent", "Mozilla/5.0 (Android Emulator) Chrome/120.0")
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.FillBounds
            )
            Text(
                text = "Still Fantacy",
                color = Color.White,
                modifier = Modifier
                    .padding(start = 2.dp,bottom = 4.dp)
                    .align(Alignment.BottomStart)
            )
        }
        Text(
            text = "Jay Chou",
            color = Color.LightGray,
            modifier = Modifier.padding(top = 4.dp, start = 2.dp),
            style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Bold)
        )
    }
}
@Composable
fun Greeting(name: String) {
    Text(text = "Hello $name!", color = Color.White)
}

@Preview(showBackground = true, name = "Preview LoadingSection")
@Composable
fun DefaultPreview() {
    SpotifyTheme {
        Surface {
            AlbumCover()
        }
    }
}

