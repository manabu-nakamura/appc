package com.github.manabu_nakamura.game

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.github.manabu_nakamura.game.ui.theme.GameTheme

class MainActivity : ComponentActivity() {
    private companion object {
        private const val MAX = 40
    }

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(
            savedInstanceState
        )
//        enableEdgeToEdge()
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
//            window.isNavigationBarContrastEnforced = false
//        }
        setContent {
            GameTheme {
                WindowCompat.enableEdgeToEdge(
                    window
                )
                WindowCompat.getInsetsController(
                    window,
                    window.decorView
                ).run {
                    isAppearanceLightStatusBars = !isSystemInDarkTheme()
                    isAppearanceLightNavigationBars = !isSystemInDarkTheme()
                }
                Surface {
                    var message by rememberSaveable {
                        mutableStateOf(
                            getString(
                                R.string.message0,
                                MAX - 1
                            )
                        )
                    }
                    var height by remember {
                        mutableStateOf(
                            0.dp
                        )
                    }
                    Column(
                        Modifier.verticalScroll(
                            rememberScrollState()
                        )
                    ) {
                        var answer by rememberSaveable {
                            mutableIntStateOf(
                                (Math.random() * MAX).toInt()
                            )
                        }//answer = 0 ~ MAX - 1
                        var count by rememberSaveable {
                            mutableIntStateOf(
                                0
                            )
                        }
                        val list = rememberSaveable {
                            List(
                                MAX
                            ) {
                                false
                            }.toMutableStateList()
                        }//list[0 ~ MAX - 1] = false
                        Spacer(
                            Modifier.height(
                                height
                            )
                        )
                        for (i in 0 until MAX) {
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .toggleable(
                                        list[i],
                                        onValueChange = {
                                            count++
                                            message = getString(
                                                if (i < answer) {
                                                    R.string.message1
                                                } else if (i == answer) {
                                                    R.string.message2
                                                } else {
                                                    R.string.message3
                                                },
                                                count,
                                                MAX - 1
                                            )
                                            list[i] = true
                                            if (i == answer) {
                                                answer = (Math.random() * MAX).toInt()//answer = 0 ~ MAX - 1
                                                count = 0
                                                for (j in 0 until MAX) {
                                                    list[j] = false
                                                }//list[0 ~ MAX - 1] = false
                                            }
                                        }
                                    )
                            ) {
                                Checkbox(
                                    list[i],
                                    null
                                )
                                Spacer(
                                    Modifier.width(
                                        10.dp
                                    )
                                )
                                Text(
                                    i.toString()
                                )
                            }
                        }
                        Spacer(
                            Modifier.windowInsetsBottomHeight(
                                WindowInsets.systemBars
                            )
                        )
                    }
                    val localDensity = LocalDensity.current
                    Column(
                        Modifier.onGloballyPositioned { layoutCoordinates ->
                            with(
                                localDensity
                            ) {
                                height = layoutCoordinates.size.height.toDp()
                            }
                        }
                    ) {
                        Spacer(
                            Modifier
                                .fillMaxWidth()
                                .windowInsetsTopHeight(
                                    WindowInsets.systemBars
                                )
                                .background(
                                    MaterialTheme.colorScheme.surfaceContainer
                                )
                        )
                        Text(
                            message,
                            Modifier
                                .fillMaxWidth()
                                .background(
                                    MaterialTheme.colorScheme.surfaceContainer
                                ),
                            fontSize = 20.sp
                        )
                    }
                }
            }
        }
    }
}