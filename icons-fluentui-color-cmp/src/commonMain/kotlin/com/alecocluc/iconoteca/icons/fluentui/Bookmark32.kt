package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Bookmark32: ImageVector
    get() {
        if (_Bookmark32 != null) {
            return _Bookmark32!!
        }
        _Bookmark32 = ImageVector.Builder(
            name = "Bookmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(6f, 5.21f), end = Offset(19.97f, 23.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.2f, 3f)
                arcTo(4.2f, 4.2f, 0f, false, false, 6f, 7.2f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, false, 1.59f, 0.81f)
                lineTo(16f, 22.73f)
                lineToRelative(8.41f, 6.08f)
                arcTo(1f, 1f, 0f, false, false, 26f, 28f)
                verticalLineTo(7.2f)
                arcTo(4.2f, 4.2f, 0f, false, false, 21.8f, 3f)
                horizontalLineTo(10.2f)
                close()
            }
        }.build()
        return _Bookmark32!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark32: ImageVector? = null
