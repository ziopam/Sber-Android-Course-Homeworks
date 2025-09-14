package chib.learning.to.homework_3

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import chib.learning.to.homework_3.ui.theme.HomeWork_3Theme
import dagger.hilt.android.AndroidEntryPoint
import androidx.hilt.navigation.compose.hiltViewModel
import chib.learning.to.homework_3.room.PostEntity
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import chib.learning.to.homework_3.ui.theme.Purple40

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeWork_3Theme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen(viewModel: MainViewModel = hiltViewModel()) {
    val posts by viewModel.posts
    val isLoading by viewModel.loading
    val errorMessage by viewModel.errorMessage

    Column (
        Modifier.fillMaxSize().systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(modifier = Modifier.weight(0.9f).fillMaxWidth().padding(5.dp)){
            if (isLoading){
                CircularProgressIndicator( modifier = Modifier.align(Alignment.Center).height(100.dp).width(100.dp))
            } else {
                if( errorMessage != null) {
                    Toast.makeText(
                        LocalContext.current,
                        errorMessage,
                        Toast.LENGTH_LONG
                    ).show()
                }

                LazyColumn (){
                    items(posts){post ->
                        PostCard(post, onDeletePost = { postEntity ->
                            viewModel.deletePost(postEntity)
                        })
                    }
                }
            }
        }

        Button(onClick = {viewModel.loadPosts()}, enabled = !isLoading,
            modifier = Modifier
            .weight(0.1f)
            .fillMaxWidth()
            .padding(10.dp)) {
            Text("Load Posts", fontSize = 20.sp)
        }

    }

}

@Composable
fun MainScreenPreview(){
    val posts = listOf(
        PostEntity(1, 1, "Title 1", "Body 1"),
        PostEntity(2, 1, "Title 2", "Body 2")
    )
    val isLoading = false
    val errorMessage = null

    Column (
        Modifier.fillMaxSize().systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(modifier = Modifier.weight(0.9f).fillMaxWidth().padding(5.dp)){
            if (isLoading){
                CircularProgressIndicator( modifier = Modifier.align(Alignment.Center).height(100.dp).width(100.dp))
            } else {


                LazyColumn (){
                    items(posts){post ->
                        PostCard(post, onDeletePost = { postEntity ->
                            // Simulate delete action
                            println("Deleted post: ${postEntity.title}")
                        })
                    }
                }
            }
        }

        Button(onClick = {},
            modifier = Modifier
                .weight(0.1f)
                .fillMaxWidth()
                .padding(10.dp)) {
            Text("Load Posts", fontSize = 20.sp)
        }
    }
}

@Composable
fun PostCard(postEntity: PostEntity, onDeletePost: (PostEntity) -> Unit) {
    var expanded = remember { mutableStateOf(false)}

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .border(
                width = 2.dp,
                color = Purple40,
                shape = RoundedCornerShape(8.dp)
            ).combinedClickable(
                onClick = {  },
                onLongClick = { expanded.value = true  }
            ),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(contentColor = Color.Black)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(10.dp)
        ) {
            Text(postEntity.title, fontSize = 20.sp)
            Text("Post ID: ${postEntity.id} / User ID: ${postEntity.userId}", fontSize = 10.sp)
            Spacer(Modifier.height(10.dp))
            Text(postEntity.body)
        }

        DropdownMenu(
            expanded = expanded.value,
            onDismissRequest = { expanded.value = false },
        ) {
            Text(
                text = "Delete Post",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .clickable(
                        onClick = {
                            onDeletePost(postEntity)
                            expanded.value = false
                        }
                    ),
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HomeWork_3Theme {
        MainScreenPreview()
    }
}