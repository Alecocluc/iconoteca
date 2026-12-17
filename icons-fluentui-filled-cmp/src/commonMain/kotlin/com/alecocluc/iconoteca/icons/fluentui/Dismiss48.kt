package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dismiss48: ImageVector
    get() {
        if (_Dismiss48 != null) {
            return _Dismiss48!!
        }
        _Dismiss48 = ImageVector.Builder(
            name = "Dismiss48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.56f, 6.44f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.12f, 2.12f)
                lineTo(21.88f, 24f)
                lineTo(6.44f, 39.44f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.12f, 2.12f)
                lineTo(24f, 26.12f)
                lineToRelative(15.44f, 15.44f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.12f, -2.12f)
                lineTo(26.12f, 24f)
                lineTo(41.56f, 8.56f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.12f, -2.12f)
                lineTo(24f, 21.88f)
                lineTo(8.56f, 6.44f)
                close()
            }
        }.build()
        return _Dismiss48!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss48: ImageVector? = null
