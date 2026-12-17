package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Heart28: ImageVector
    get() {
        if (_Heart28 != null) {
            return _Heart28!!
        }
        _Heart28 = ImageVector.Builder(
            name = "Heart28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-3.25f, -2f), end = Offset(9.61f, 24.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.6f, 6.2f)
                arcToRelative(6.52f, 6.52f, 0f, true, true, 9.51f, 8.9f)
                lineToRelative(-9.58f, 9.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0f)
                lineTo(3.89f, 15.1f)
                arcToRelative(6.52f, 6.52f, 0f, true, true, 9.5f, -8.92f)
                lineToRelative(0.61f, 0.68f)
                lineToRelative(0.6f, -0.68f)
                close()
            }
        }.build()
        return _Heart28!!
    }

@Suppress("ObjectPropertyName")
private var _Heart28: ImageVector? = null
