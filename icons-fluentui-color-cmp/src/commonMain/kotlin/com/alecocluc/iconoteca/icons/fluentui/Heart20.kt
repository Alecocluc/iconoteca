package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Heart20: ImageVector
    get() {
        if (_Heart20 != null) {
            return _Heart20!!
        }
        _Heart20 = ImageVector.Builder(
            name = "Heart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-1.5f, -1f), end = Offset(7.07f, 16.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.39f, 4.29f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -6.13f, -0.02f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, 0.02f, 6.2f)
                lineToRelative(6.27f, 6.33f)
                curveToRelative(0.26f, 0.27f, 0.69f, 0.27f, 0.95f, 0f)
                lineToRelative(6.24f, -6.3f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -0.02f, -6.19f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -6.13f, -0.01f)
                lineToRelative(-0.6f, 0.6f)
                lineToRelative(-0.6f, -0.61f)
                close()
            }
        }.build()
        return _Heart20!!
    }

@Suppress("ObjectPropertyName")
private var _Heart20: ImageVector? = null
