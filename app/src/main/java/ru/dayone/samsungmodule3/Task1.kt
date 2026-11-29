package ru.dayone.samsungmodule3

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class MyItem(
    @field:DrawableRes val iconRes: Int,
    @field:StringRes val title: Int,
    @field:StringRes val description: Int,
)

val myItems = listOf(
    MyItem(
        R.drawable.ic_launcher_foreground,
        R.string.test1,
        R.string.test1desc,
    ),
    MyItem(
        R.drawable.ic_launcher_foreground,
        R.string.test2,
        R.string.test2desc,
    ),
    MyItem(
        R.drawable.ic_launcher_foreground,
        R.string.test3,
        R.string.test3desc,
    )
)

@Composable
fun Task1(paddingValues: PaddingValues) {
    LazyColumn(contentPadding = paddingValues) {
        items(myItems) {
            MyItemDelegate(it)
        }
    }
}

@Composable
fun MyItemDelegate(
    data: MyItem,
) {
    Card(
        modifier = Modifier
            .padding(5.dp)
            .fillMaxWidth(),
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(data.iconRes),
                contentDescription = stringResource(data.title) + " image",
                modifier = Modifier.size(64.dp)
            )
            Column {
                Text(text = stringResource(data.title))
                Text(text = stringResource(data.description))
            }
        }
    }
}

@Preview
@Composable
fun MyItemDelegatePreview() {
    MyItemDelegate(
        MyItem(
            R.drawable.ic_launcher_foreground,
            R.string.test1,
            R.string.test1desc,
        ),
    )
}

@Preview
@Composable
fun Task1Preview() {
    Task1(paddingValues = PaddingValues(5.dp))
}