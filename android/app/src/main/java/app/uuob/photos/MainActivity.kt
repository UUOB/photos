package app.uuob.photos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Photo
import androidx.compose.runtime.remember
import app.uuob.kit.AppInfo
import app.uuob.kit.AppTheme
import app.uuob.kit.Colors
import app.uuob.kit.Gate
import app.uuob.kit.Uuob

/** Who Photos is, for UUOB and its connect screen. */
val photosApp = AppInfo(
  id = "photos",
  name = "Photos",
  noun = "photos",
  icon = Icons.Rounded.Photo,
  color = Colors.of("orange"),
  version = BuildConfig.VERSION_NAME,
)

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    enableEdgeToEdge()
    super.onCreate(savedInstanceState)
    Uuob.init(applicationContext, photosApp)
    setContent {
      AppTheme(photosApp.color) {
        val model = remember { PhotosModel(applicationContext) }
        Gate { PhotosScreen(model) }
      }
    }
  }
}
