package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Bookmark16: ImageVector
    get() {
        if (_Bookmark16 != null) {
            return _Bookmark16!!
        }
        _Bookmark16 = ImageVector.Builder(
            name = "Bookmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(3f, 3.02f), end = Offset(9.3f, 11.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.78f, 13.92f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 13.5f)
                verticalLineTo(4.01f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcTo(2f, 2f, 0f, false, true, 13f, 4f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, 0.42f)
                lineTo(8f, 11.1f)
                lineToRelative(-4.22f, 2.82f)
                close()
            }
        }.build()
        return _Bookmark16!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark16: ImageVector? = null
