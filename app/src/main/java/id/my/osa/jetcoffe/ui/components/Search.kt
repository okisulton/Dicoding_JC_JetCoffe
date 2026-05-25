package id.my.osa.jetcoffe.ui.components

import android.graphics.drawable.Icon
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LeadingIconTab
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter.Companion.tint
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import id.my.osa.jetcoffe.R
import id.my.osa.jetcoffe.ui.theme.JetCoffeTheme
import kotlin.math.min

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Search(modifier: Modifier = Modifier) {
    SearchBar(
        inputField = {
            SearchBarDefaults.InputField(
                query = "",
                onQueryChange = { },
                onSearch = { },
                expanded = false,
                onExpandedChange = { },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                placeholder = {
                    Text(
                        text = stringResource(R.string.placeholder_search),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            )
        },
        expanded = false,
        onExpandedChange = { },
        shape = MaterialTheme.shapes.large,
        colors = SearchBarDefaults.colors(
            containerColor = MaterialTheme.colorScheme.background,
        ),
        modifier = modifier
            .padding(horizontal = 16.dp)
            .padding(top = 0.dp)
            .fillMaxWidth()
            .heightIn(min = 48.dp)
    ) { }
}

@Preview
@Composable
private fun SearchPreview() {
    JetCoffeTheme {
        Search()
    }
}