package id.my.osa.jetcoffe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.my.osa.jetcoffe.model.Category
import id.my.osa.jetcoffe.model.Menu
import id.my.osa.jetcoffe.model.dummyBestSellerMenu
import id.my.osa.jetcoffe.model.dummyCategory
import id.my.osa.jetcoffe.model.dummyMenu
import id.my.osa.jetcoffe.ui.components.CategoryItem
import id.my.osa.jetcoffe.ui.components.HomeSection
import id.my.osa.jetcoffe.ui.components.MenuItem
import id.my.osa.jetcoffe.ui.components.Search
import id.my.osa.jetcoffe.ui.components.SectionText
import id.my.osa.jetcoffe.ui.theme.JetCoffeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetCoffeTheme {
                JetCoffeApp()
            }
        }
    }
}

@Composable
fun JetCoffeApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            it.icon,
                            contentDescription = stringResource(it.label)
                        )
                    },
                    label = { Text(stringResource(it.label)) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                when (currentDestination) {
                    AppDestinations.HOME -> HomeContent()
                    AppDestinations.FAVORITE -> PlaceholderScreen(stringResource(R.string.menu_favorite))
                    AppDestinations.PROFILE -> PlaceholderScreen(stringResource(R.string.menu_profile))
                }
            }
        }
    }
}

@Composable
fun HomeContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Banner()
        HomeSection(
            title = stringResource(R.string.section_category),
            content = { CategoryRow() }
        )
        HomeSection(
            title = stringResource(R.string.section_favorite_menu),
            content = { MenuRow(dummyMenu) }
        )
        HomeSection(
            title = stringResource(R.string.section_best_seller_menu),
            content = { MenuRow(dummyBestSellerMenu) }
        )
    }
}

@Composable
fun PlaceholderScreen(
    text: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text)
    }
}

@Preview
@Composable
private fun JetCoffeAppPreview() {
    JetCoffeApp()
}

enum class AppDestinations(
    val icon: ImageVector,
    @StringRes val label: Int
) {
    HOME(Icons.Default.Home, R.string.menu_home),
    FAVORITE(Icons.Default.Favorite, R.string.menu_favorite),
    PROFILE(Icons.Default.AccountBox, R.string.menu_profile)
}

@Composable
fun Banner(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(160.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.banner),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Search()
    }
}

//@Preview
@Composable
private fun BannerPreview() {
    JetCoffeTheme() {
        Banner()
    }
}

@Composable
fun CategoryRow(modifier: Modifier = Modifier) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        items(dummyCategory.size) { index ->
            CategoryItem(category = dummyCategory[index])
        }
    }
}

//@Preview (showBackground = true)
@Composable
private fun CategoryRowPreview() {
    CategoryRow()
}

@Composable
fun MenuRow(
    menu: List<Menu>,
    modifier: Modifier = Modifier
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        items(menu.size) { index ->
            MenuItem(menu = menu[index])
        }
    }
}

//@Preview(showBackground = true)
@Composable
private fun MenuRowPreview() {
    MenuRow(
        dummyBestSellerMenu
    )
}

