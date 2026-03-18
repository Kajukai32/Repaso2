package com.arturojas32.repaso2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.arturojas32.repaso2.navigation.NavigationWrapper
import com.arturojas32.repaso2.ui.theme.Repaso2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Repaso2Theme {
                Scaffold() { innerPadding ->
//                    MyAdvancedList(modifier = Modifier.padding(innerPadding))
//                    ScrollList(modifier = Modifier.padding(innerPadding))
//                    MyGridList(modifier = Modifier.padding(innerPadding))
                    NavigationWrapper(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
