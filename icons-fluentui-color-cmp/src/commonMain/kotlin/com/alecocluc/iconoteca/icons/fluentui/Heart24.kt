package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Heart24: ImageVector
    get() {
        if (_Heart24 != null) {
            return _Heart24!!
        }
        _Heart24 = ImageVector.Builder(
            name = "Heart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-2.38f, -0.94f), end = Offset(8.14f, 21.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.82f, 5.58f)
                lineTo(12f, 6.4f)
                lineToRelative(-0.82f, -0.82f)
                arcToRelative(5.38f, 5.38f, 0f, false, false, -7.6f, 7.6f)
                lineToRelative(7.89f, 7.9f)
                curveToRelative(0.3f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineToRelative(7.9f, -7.9f)
                arcToRelative(5.38f, 5.38f, 0f, true, false, -7.61f, -7.6f)
                close()
            }
        }.build()
        return _Heart24!!
    }

@Suppress("ObjectPropertyName")
private var _Heart24: ImageVector? = null
