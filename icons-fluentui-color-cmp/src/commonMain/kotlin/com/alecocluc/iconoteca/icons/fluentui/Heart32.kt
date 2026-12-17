package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Heart32: ImageVector
    get() {
        if (_Heart32 != null) {
            return _Heart32!!
        }
        _Heart32 = ImageVector.Builder(
            name = "Heart32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-4.13f, -3.14f), end = Offset(11.38f, 28.74f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.53f, 7.12f)
                arcToRelative(7.46f, 7.46f, 0f, true, false, -11.54f, 9.42f)
                lineToRelative(11.28f, 12.14f)
                arcToRelative(1f, 1f, 0f, false, false, 1.46f, 0f)
                lineTo(28f, 16.58f)
                arcToRelative(7.48f, 7.48f, 0f, true, false, -11.59f, -9.4f)
                lineToRelative(-0.42f, 0.6f)
                lineToRelative(-0.46f, -0.66f)
                close()
            }
        }.build()
        return _Heart32!!
    }

@Suppress("ObjectPropertyName")
private var _Heart32: ImageVector? = null
