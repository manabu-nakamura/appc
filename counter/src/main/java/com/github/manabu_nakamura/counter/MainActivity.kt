package com.github.manabu_nakamura.counter

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ComposeMaterial3Flags
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedToggleButton
import androidx.compose.material3.ElevatedToggleButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalToggleButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedToggleButton
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.SelectableDropdownMenuItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.github.manabu_nakamura.counter.ui.theme.CounterTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    @OptIn(
        ExperimentalMaterial3Api::class
    )
    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(
            savedInstanceState
        )
//        val darkTheme = when (theme()) {
//            0 -> false
//            1 -> true
//            else -> resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
//        }
//        val systemBarStyle = if (darkTheme) {
//            SystemBarStyle.dark(
//                Color.TRANSPARENT
//            )
//        } else {
//            SystemBarStyle.light(
//                Color.TRANSPARENT,
//                Color.TRANSPARENT
//            )
//        }
//        enableEdgeToEdge(
//            systemBarStyle,
//            systemBarStyle
//        )
        ComposeMaterial3Flags.isBottomSheetPartiallyExpandedDeterministicEnabled = false
        setContent {
            CounterTheme(
                darkTheme()
            ) {
                WindowCompat.enableEdgeToEdge(
                    window
                )
                WindowCompat.getInsetsController(
                    window,
                    window.decorView
                ).run {
                    isAppearanceLightStatusBars = !darkTheme()
                    isAppearanceLightNavigationBars = !darkTheme()
                }
                Surface(
                    Modifier.fillMaxSize()
                ) {
                    Column(
                        Modifier
                            .verticalScroll(
                                rememberScrollState()
                            )
                            .padding(
                                horizontal = 5.dp
                            ),
                        Arrangement.Bottom
                    ) {
                        var value by rememberSaveable {
                            mutableIntStateOf(
                                0
                            )
                        }
                        Text(
                            value.toString(),
                            Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                        Button(
                            {
                                value++
                            },
                            ButtonDefaults.shapes(),
                            Modifier.fillMaxWidth()
                        ) {
                            Text(
                                stringResource(
                                    R.string.count
                                )
                            )
                        }
                        Button(
                            {
                                value = 0
                            },
                            ButtonDefaults.shapes(),
                            Modifier.fillMaxWidth()
                        ) {
                            Text(
                                stringResource(
                                    R.string.reset
                                )
                            )
                        }
                        var bottomSheet by rememberSaveable {
                            mutableStateOf(
                                false
                            )
                        }
                        val themes = stringArrayResource(
                            R.array.theme
                        )
//                        val icons = listOf(
//                            R.drawable.outline_light_mode_24,
//                            R.drawable.outline_dark_mode_24,
//                            R.drawable.outline_android_24
//                        )
                        val selectedIndex = theme()
                        if (bottomSheet) {
                            ModalBottomSheet(
                                {
                                    bottomSheet = false
                                }
                            ) {
                                Column(
                                    Modifier.padding(
                                        horizontal = 10.dp
                                    )
                                ) {
                                    themes.forEachIndexed { index, theme ->
                                        ToggleButton(
                                            selectedIndex == index,
                                            {
                                                theme(
                                                    index
                                                )
                                            },
                                            icon = {
                                            },
                                            colors = ElevatedToggleButtonDefaults.colors()
                                        ) {
                                            Text(
                                                theme,
                                                Modifier.fillMaxWidth()
                                            )
                                        }
                                    }
                                    HorizontalDivider()
                                    ToggleButton(
                                        false,
                                        {
                                            theme(
                                                2
                                            )
                                        },
                                        icon = {
                                            Icon(
                                                painterResource(
                                                    R.drawable.outline_restart_alt_24
                                                ),
                                                stringResource(
                                                    R.string.reset
                                                )
                                            )
                                        },
                                        colors = ElevatedToggleButtonDefaults.colors()
                                    ) {
                                        Text(
                                            stringResource(
                                                R.string.reset
                                            ),
                                            Modifier.fillMaxWidth()
                                        )
                                    }
                                }
                            }
                        }
                        var dialog by rememberSaveable {
                            mutableStateOf(
                                false
                            )
                        }
                        if (dialog) {
                            AlertDialog(
                                {
                                    dialog = false
                                },
                                {
                                    TextButton(
                                        {
                                            dialog = false
                                        },
                                        ButtonDefaults.shapes()
                                    ) {
                                        Text(
                                            stringResource(
                                                R.string.ok
                                            )
                                        )
                                    }
                                },
                                title = {
                                    Text(
                                        stringResource(
                                            R.string.app_name
                                        )
                                    )
                                },
                                text = {
//                                    Text(stringResource(R.string.copyright))
                                    Text(
                                        buildAnnotatedString {
                                            append(
                                                stringResource(
                                                    R.string.copyright1
                                                )
                                            )
                                            withLink(
                                                LinkAnnotation.Url(
                                                    stringResource(
                                                        R.string.copyright2
                                                    ),
                                                    TextLinkStyles(
                                                        SpanStyle(
                                                            MaterialTheme.colorScheme.primary,
                                                            textDecoration = TextDecoration.Underline
                                                        )
                                                    )
                                                )
                                            ) {
                                                append(
                                                    stringResource(
                                                        R.string.copyright3
                                                    )
                                                )
                                            }
                                        }
                                    )
                                }
                            )
                        }
                        ButtonGroup(
                            {
                                ButtonGroupDefaults.OverflowIndicator(
                                    it
                                )
                            }
                        ) {
                            themes.forEachIndexed { index, theme ->
                                toggleableItem(
                                    selectedIndex == index,
                                    theme,
                                    {
                                        theme(
                                            index
                                        )
                                    }
                                )
                            }
                        }
                        ButtonGroup(
                            {
                                ButtonGroupDefaults.OverflowIndicator(
                                    it
                                )
                            }
                        ) {
                            themes.forEachIndexed { index, theme ->
                                customItem(
                                    {
                                        val interactionSource = remember {
                                            MutableInteractionSource()
                                        }
                                        Box(
                                            Modifier.animateWidth(
                                                interactionSource
                                            )
                                        ) {
                                            TooltipBox(
                                                TooltipDefaults.rememberTooltipPositionProvider(
                                                    TooltipAnchorPosition.Above
                                                ),
                                                {
                                                    PlainTooltip {
                                                        Text(
                                                            theme
                                                        )
                                                    }
                                                },
                                                rememberTooltipState()
                                            ) {
                                                FilledTonalToggleButton(
                                                    selectedIndex == index,
                                                    {
                                                        theme(
                                                            index
                                                        )
                                                    },
                                                    Modifier.fillMaxWidth(),
                                                    contentPadding = ButtonDefaults.ContentPadding,
                                                    interactionSource = interactionSource
                                                ) {
                                                    Text(
                                                        theme,
                                                        overflow = TextOverflow.Visible,
                                                        softWrap = false
                                                    )
                                                }
                                            }
                                        }
                                    },
                                    {
                                        DropdownMenuItem(
                                            {
                                                Text(
                                                    theme
                                                )
                                            },
                                            {
                                                theme(
                                                    index
                                                )
                                            },
                                            trailingIcon = {
                                                if (selectedIndex == index) {
                                                    Icon(
                                                        painterResource(
                                                            R.drawable.outline_check_24
                                                        ),
                                                        null
                                                    )
                                                }
                                            }
                                        )
                                    }
                                )
                            }
                        }
                        Row(
                            Modifier.fillMaxWidth(),
                            Arrangement.spacedBy(
                                ButtonGroupDefaults.ConnectedSpaceBetween
                            )
                        ) {
                            themes.forEachIndexed { index, theme ->
                                ToggleButton(
                                    selectedIndex == index,
                                    {
                                        theme(
                                            index
                                        )
                                    },
                                    Modifier.weight(
                                        1f
                                    ),
//                                    shapes = when (index) {
//                                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
//                                        themes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
//                                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
//                                    }
//                                    shapes = ButtonGroupDefaults.connectedMiddleButtonShapes()
                                ) {
                                    Text(
                                        theme
                                    )
                                }
                            }
                        }
                        Row(
                            Modifier.fillMaxWidth(),
                            Arrangement.spacedBy(
                                ButtonGroupDefaults.ConnectedSpaceBetween
                            )
                        ) {
                            themes.forEachIndexed { index, theme ->
                                ToggleButton(
                                    selectedIndex == index,
                                    {
                                        theme(
                                            index
                                        )
                                    },
                                    Modifier.weight(
                                        1f
                                    ),
                                    shapes = when (index) {
                                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                        themes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                    }
//                                    shapes = ButtonGroupDefaults.connectedMiddleButtonShapes()
                                ) {
                                    Text(
                                        theme
                                    )
                                }
                            }
                        }
                        Row(
                            Modifier.fillMaxWidth(),
                            Arrangement.spacedBy(
                                ButtonGroupDefaults.ConnectedSpaceBetween
                            )
                        ) {
                            themes.forEachIndexed { index, theme ->
                                ToggleButton(
                                    selectedIndex == index,
                                    {
                                        theme(
                                            index
                                        )
                                    },
                                    Modifier.weight(
                                        1f
                                    ),
//                                    shapes = when (index) {
//                                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
//                                        themes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
//                                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
//                                    }
                                    shapes = ButtonGroupDefaults.connectedMiddleButtonShapes()
                                ) {
                                    Text(
                                        theme
                                    )
                                }
                            }
                        }
                        Row(
                            Modifier.fillMaxWidth(),
                            Arrangement.spacedBy(
                                ButtonGroupDefaults.ConnectedSpaceBetween
                            )
                        ) {
                            themes.forEachIndexed { index, theme ->
                                Box(
                                    Modifier.weight(
                                        1f
                                    )
                                ) {
                                    TooltipBox(
                                        TooltipDefaults.rememberTooltipPositionProvider(
                                            TooltipAnchorPosition.Above
                                        ),
                                        {
                                            PlainTooltip {
                                                Text(
                                                    theme
                                                )
                                            }
                                        },
                                        rememberTooltipState()
                                    ) {
                                        FilledTonalToggleButton(
                                            selectedIndex == index,
                                            {
                                                theme(
                                                    index
                                                )
                                            },
                                            Modifier.fillMaxWidth(),
                                            shapes = when (index) {
                                                0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                                themes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                                else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                            }
//                                            shapes = ButtonGroupDefaults.connectedMiddleButtonShapes()
                                        ) {
                                            Text(
                                                theme
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        FlowRow(
//                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(
                                ButtonGroupDefaults.ConnectedSpaceBetween
                            )
                        ) {
                            themes.forEachIndexed { index, theme ->
                                ToggleButton(
                                    selectedIndex == index,
                                    {
                                        theme(
                                            index
                                        )
                                    },
//                                    Modifier.weight(
//                                        1f
//                                    ),
                                    shapes = when (index) {
                                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                        themes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                    }
//                                    shapes = ButtonGroupDefaults.connectedMiddleButtonShapes()
                                ) {
                                    Text(
                                        theme
                                    )
                                }
                            }
                        }
                        FlowRow(
//                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(
                                ButtonGroupDefaults.ConnectedSpaceBetween
                            )
                        ) {
                            themes.forEachIndexed { index, theme ->
                                ElevatedToggleButton(
                                    selectedIndex == index,
                                    {
                                        theme(
                                            index
                                        )
                                    },
//                                    Modifier.weight(
//                                        1f
//                                    ),
                                    shapes = when (index) {
                                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                        themes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                    }
//                                    shapes = ButtonGroupDefaults.connectedMiddleButtonShapes()
                                ) {
                                    Text(
                                        theme
                                    )
                                }
                            }
                        }
                        FlowRow(
//                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(
                                ButtonGroupDefaults.ConnectedSpaceBetween
                            )
                        ) {
                            themes.forEachIndexed { index, theme ->
                                FilledTonalToggleButton(
                                    selectedIndex == index,
                                    {
                                        theme(
                                            index
                                        )
                                    },
//                                    Modifier.weight(
//                                        1f
//                                    ),
                                    shapes = when (index) {
                                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                        themes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                    }
//                                    shapes = ButtonGroupDefaults.connectedMiddleButtonShapes()
                                ) {
                                    Text(
                                        theme
                                    )
                                }
                            }
                        }
                        FlowRow(
//                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(
                                ButtonGroupDefaults.ConnectedSpaceBetween
                            )
                        ) {
                            themes.forEachIndexed { index, theme ->
                                OutlinedToggleButton(
                                    selectedIndex == index,
                                    {
                                        theme(
                                            index
                                        )
                                    },
//                                    Modifier.weight(
//                                        1f
//                                    ),
                                    shapes = when (index) {
                                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                        themes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                    }
//                                    shapes = ButtonGroupDefaults.connectedMiddleButtonShapes()
                                ) {
                                    Text(
                                        theme
                                    )
                                }
                            }
                        }
                        Row {
                            Box {
                                var expanded by rememberSaveable {
                                    mutableStateOf(
                                        false
                                    )
                                }
                                TooltipBox(
                                    TooltipDefaults.rememberTooltipPositionProvider(
                                        TooltipAnchorPosition.Above
                                    ),
                                    {
                                        PlainTooltip {
                                            Text(
                                                stringResource(
                                                    R.string.theme
                                                )
                                            )
                                        }
                                    },
                                    rememberTooltipState()
                                ) {
                                    IconButton(
                                        {
                                            expanded = !expanded
                                        },
                                        IconButtonDefaults.shapes()
                                    ) {
                                        Icon(
                                            painterResource(
                                                R.drawable.outline_palette_24
                                            ),
                                            stringResource(
                                                R.string.theme
                                            )
                                        )
                                    }
                                }
                                DropdownMenu(
                                    expanded,
                                    {
                                        expanded = false
                                    }
                                ) {
                                    themes.forEachIndexed { index, theme ->
                                        SelectableDropdownMenuItem(
                                            selectedIndex == index,
                                            {
                                                theme(
                                                    index
                                                )
                                            },
                                            {
                                                Text(
                                                    theme
                                                )
                                            },
                                            MenuDefaults.itemShape(
                                                index,
                                                themes.size
                                            )
//                                            leadingIcon = {
//                                                Icon(
//                                                    painterResource(
//                                                        icons[index]
//                                                    ),
//                                                    theme
//                                                )
//                                            }
                                        )
                                    }
                                }
                            }
                            TooltipBox(
                                TooltipDefaults.rememberTooltipPositionProvider(
                                    TooltipAnchorPosition.Above
                                ),
                                {
                                    PlainTooltip {
                                        Text(
                                            stringResource(
                                                R.string.theme
                                            )
                                        )
                                    }
                                },
                                rememberTooltipState()
                            ) {
                                IconButton(
                                    {
                                        bottomSheet = true
                                    },
                                    IconButtonDefaults.shapes()
                                ) {
                                    Icon(
                                        painterResource(
                                            R.drawable.outline_palette_24
                                        ),
                                        stringResource(
                                            R.string.theme
                                        )
                                    )
                                }
                            }
                            TooltipBox(
                                TooltipDefaults.rememberTooltipPositionProvider(
                                    TooltipAnchorPosition.Above
                                ),
                                {
                                    PlainTooltip {
                                        Text(
                                            stringResource(
                                                R.string.about
                                            )
                                        )
                                    }
                                },
                                rememberTooltipState()
                            ) {
                                IconButton(
                                    {
                                        dialog = true
                                    },
                                    IconButtonDefaults.shapes()
                                ) {
                                    Icon(
                                        painterResource(
                                            R.drawable.outline_info_24
                                        ),
                                        stringResource(
                                            R.string.about
                                        )
                                    )
                                }
                            }
                        }
                        Spacer(
                            Modifier.windowInsetsBottomHeight(
                                WindowInsets.systemBars
                            )
                        )
                    }
                }
            }
        }
    }

    private companion object {
        private val Context.dataStore by preferencesDataStore(
            "settings"
        )
        private val THEME = intPreferencesKey(
            "theme"
        )
    }

    private fun theme(): Int {
        return runBlocking {
            dataStore.data.first()[THEME] ?: 2
        }
    }

    private fun theme(
        theme: Int
    ) {
        runBlocking {
            dataStore.edit {
                it[THEME] = theme
            }
        }
        recreate()
    }

    @Composable
    private fun darkTheme(): Boolean {
        return when (theme()) {
            0 -> false
            1 -> true
            else -> isSystemInDarkTheme()
        }
    }
}