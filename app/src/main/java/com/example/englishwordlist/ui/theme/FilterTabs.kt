// FilterTabs.kt 파일

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.englishwordlist.ui.theme.FilterButton
import com.example.englishwordlist.ui.theme.FilterState

// FilterState는 import 되어 있다고 가정

@Composable
fun FilterTabs(
    modifier: Modifier = Modifier,
    currentFilter: FilterState,
    onFilterChange: (FilterState) -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        FilterButton(
            text = "전체 단어",
            isSelected = currentFilter == FilterState.ALL,
            onClick = { onFilterChange(FilterState.ALL) }
        )
        FilterButton(
            text = "외운 단어",
            isSelected = currentFilter == FilterState.REMEMBERED,
            onClick = { onFilterChange(FilterState.REMEMBERED) }
        )
        FilterButton(
            text = "미외운 단어",
            isSelected = currentFilter == FilterState.FORGET,
            onClick = { onFilterChange(FilterState.FORGET) }
        )
    }
}


