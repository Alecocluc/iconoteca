package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Mic32: ImageVector
    get() {
        if (_Mic32 != null) {
            return _Mic32!!
        }
        _Mic32 = ImageVector.Builder(
            name = "Mic32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(6f, 8.56f), end = Offset(15.23f, 31.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -9f, 9.95f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3.05f)
                arcTo(10f, 10f, 0f, false, true, 6f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(7f, -2.55f), end = Offset(17.07f, 33.45f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _Mic32!!
    }

@Suppress("ObjectPropertyName")
private var _Mic32: ImageVector? = null
