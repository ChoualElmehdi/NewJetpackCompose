    package com.example.mytest

    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.activity.enableEdgeToEdge
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.RowScope
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.padding
    import androidx.compose.material3.Button
    import androidx.compose.material3.Scaffold
    import androidx.compose.material3.Text
    import androidx.compose.runtime.Composable
    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.mutableStateOf
    import androidx.compose.runtime.remember
    import androidx.compose.runtime.setValue
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.dp
    import androidx.compose.ui.unit.sp
    import com.example.mytest.composantes.Augmentation
    import com.example.mytest.ui.theme.MytestTheme
    import com.example.mytest.composantes.Text

    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContent {
                Column(
                    modifier = Modifier.padding(top = 20.dp)
                ) {
                    Column {
                        Text("Elmehdi", size = 22)
                        Text("Aymen", size = 14)
                    }
                    Row(
                        modifier = Modifier.padding(top = 40.dp)
                    ) {
                        Text("Elmehdi",20,size = 14)
                        Text("Aymen", size = 14)
                    }
                }
                Column(modifier = Modifier.padding(top = 310.dp)) {
                    Augmentation()



                }

            }
        }
    }

    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }



    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        MytestTheme {
            Greeting("Android")
        }
    }