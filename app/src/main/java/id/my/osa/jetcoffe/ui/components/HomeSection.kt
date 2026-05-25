package id.my.osa.jetcoffe.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HomeSection(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Column(modifier) {
        SectionText(title = title)
        content()
    }
}

@Preview
@Composable
private fun HomeSectionPreview() {
    HomeSection(
        title = "Favorite Menu",
        modifier = Modifier,
        content = {
            MenuItem(
                menu = id.my.osa.jetcoffe.model.dummyMenu[0],
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    )
}