package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Mic20: ImageVector
    get() {
        if (_Mic20 != null) {
            return _Mic20!!
        }
        _Mic20 = ImageVector.Builder(
            name = "Mic20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(4f, 5f), end = Offset(10f, 19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -5f, 5.92f)
                verticalLineToRelative(1.58f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-1.58f)
                arcTo(6f, 6f, 0f, false, true, 4f, 10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(5.5f, -0.5f), end = Offset(11.5f, 19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _Mic20!!
    }

@Suppress("ObjectPropertyName")
private var _Mic20: ImageVector? = null
