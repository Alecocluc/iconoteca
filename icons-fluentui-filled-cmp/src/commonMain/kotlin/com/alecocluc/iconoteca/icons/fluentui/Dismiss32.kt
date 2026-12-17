package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dismiss32: ImageVector
    get() {
        if (_Dismiss32 != null) {
            return _Dismiss32!!
        }
        _Dismiss32 = ImageVector.Builder(
            name = "Dismiss32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.11f, 4.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 1.76f)
                lineTo(17.77f, 16f)
                lineTo(27.88f, 26.1f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.77f, 1.77f)
                lineTo(16f, 17.77f)
                lineTo(5.88f, 27.88f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.77f)
                lineTo(14.23f, 16f)
                lineTo(4.12f, 5.88f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, -1.76f)
                lineTo(16f, 14.23f)
                lineTo(26.1f, 4.12f)
                close()
            }
        }.build()
        return _Dismiss32!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss32: ImageVector? = null
