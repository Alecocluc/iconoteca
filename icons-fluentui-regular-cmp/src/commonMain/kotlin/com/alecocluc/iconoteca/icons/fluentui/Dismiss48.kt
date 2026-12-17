package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dismiss48: ImageVector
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
                moveTo(8.38f, 6.62f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineTo(22.23f, 24f)
                lineTo(6.62f, 39.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(24f, 25.77f)
                lineToRelative(15.62f, 15.61f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.76f, -1.76f)
                lineTo(25.77f, 24f)
                lineTo(41.38f, 8.38f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, -1.76f)
                lineTo(24f, 22.23f)
                lineTo(8.38f, 6.62f)
                close()
            }
        }.build()
        return _Dismiss48!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss48: ImageVector? = null
