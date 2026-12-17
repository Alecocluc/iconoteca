package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SpinnerIos16: ImageVector
    get() {
        if (_SpinnerIos16 != null) {
            return _SpinnerIos16!!
        }
        _SpinnerIos16 = ImageVector.Builder(
            name = "SpinnerIos16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 8f)
                arcTo(5.5f, 5.5f, 0f, true, true, 8f, 13.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 15f)
                arcToRelative(7f, 7f, 0f, true, false, -7f, -7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _SpinnerIos16!!
    }

@Suppress("ObjectPropertyName")
private var _SpinnerIos16: ImageVector? = null
