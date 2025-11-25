import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    // This creates the main application window
    Window(onCloseRequest = ::exitApplication, title = "Product Banner App") {
        MaterialTheme {
            ProductBanner()
        }
    }
}

@Composable
@Preview
fun ProductBanner() {
    // Box allows us to stack elements on top of each other
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomStart // Aligns the text to the bottom left
    ) {
        
        // 1. The Background Image
        // Make sure 'product.jpg' exists in your resources folder!
        try {
            Image(
                painter = painterResource("product.jpg"),
                contentDescription = "Background Product Image",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop // Crops the image to fill the screen
            )
        } catch (e: Exception) {
            // Fallback if image is missing
            Box(Modifier.fillMaxSize().background(Color.DarkGray))
            Text("Image not found: product.jpg", color = Color.White, modifier = Modifier.align(Alignment.Center))
        }

        // 2. A Gradient Overlay (Scrim)
        // This darkens the bottom of the image so text is readable
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black),
                        startY = 300f
                    )
                )
        )

        // 3. The Text Content
        Column(
            modifier = Modifier
                .padding(32.dp) // Add spacing from the edges
                .fillMaxWidth()
        ) {
            // Product Name
            Text(
                text = "Eco-Friendly Water Bottle",
                color = Color.White,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp)) // Small gap
            
            // Company Name
            Text(
                text = "GreenLife Solutions",
                color = Color.LightGray,
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(16.dp)) // Larger gap

            // Contact Info
            Text(
                text = "📧 contact@greenlifesolutions.com\n📞 +1 (555) 019-2834",
                color = Color.White,
                fontSize = 16.sp
            )
        }
    }
}