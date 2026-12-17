package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Heart16: ImageVector
    get() {
        if (_Heart16 != null) {
            return _Heart16!!
        }
        _Heart16 = ImageVector.Builder(
            name = "Heart16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-0.62f, 0.02f), end = Offset(5.7f, 13.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.54f, 3.95f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.6f, -0.01f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.02f, 4.6f)
                lineToRelative(4.7f, 4.7f)
                curveToRelative(0.2f, 0.2f, 0.52f, 0.2f, 0.71f, 0f)
                lineToRelative(4.69f, -4.68f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.61f, -4.6f)
                lineToRelative(-0.46f, 0.44f)
                lineToRelative(-0.45f, -0.45f)
                close()
            }
        }.build()
        return _Heart16!!
    }

@Suppress("ObjectPropertyName")
private var _Heart16: ImageVector? = null
