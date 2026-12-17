package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Heart48: ImageVector
    get() {
        if (_Heart48 != null) {
            return _Heart48!!
        }
        _Heart48 = ImageVector.Builder(
            name = "Heart48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-4.75f, -1.71f), end = Offset(15.69f, 42.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.26f, 10.18f)
                arcTo(10.77f, 10.77f, 0f, false, false, 7.33f, 26.56f)
                lineToRelative(15.8f, 15.1f)
                curveToRelative(0.49f, 0.46f, 1.25f, 0.46f, 1.73f, 0f)
                lineToRelative(15.8f, -15.1f)
                arcToRelative(10.77f, 10.77f, 0f, false, false, -13.93f, -16.38f)
                lineTo(24f, 12.25f)
                lineToRelative(-2.74f, -2.07f)
                close()
            }
        }.build()
        return _Heart48!!
    }

@Suppress("ObjectPropertyName")
private var _Heart48: ImageVector? = null
