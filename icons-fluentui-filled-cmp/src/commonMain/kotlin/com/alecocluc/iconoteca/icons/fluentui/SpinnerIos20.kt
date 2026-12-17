package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SpinnerIos20: ImageVector
    get() {
        if (_SpinnerIos20 != null) {
            return _SpinnerIos20!!
        }
        _SpinnerIos20 = ImageVector.Builder(
            name = "SpinnerIos20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3.5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 3.5f, 10f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                close()
            }
        }.build()
        return _SpinnerIos20!!
    }

@Suppress("ObjectPropertyName")
private var _SpinnerIos20: ImageVector? = null
