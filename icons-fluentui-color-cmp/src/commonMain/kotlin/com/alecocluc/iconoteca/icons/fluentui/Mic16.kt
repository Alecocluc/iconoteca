package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Mic16: ImageVector
    get() {
        if (_Mic16 != null) {
            return _Mic16!!
        }
        _Mic16 = ImageVector.Builder(
            name = "Mic16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF000000), 1f to Color(0xFF666666), start = Offset(8f, 7.31f), end = Offset(8f, 15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.73f, 7.31f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.33f, -0.73f, 0.74f)
                arcToRelative(5f, 5f, 0f, false, false, 4.27f, 4.94f)
                verticalLineToRelative(1.28f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, 1.46f, 0f)
                verticalLineToRelative(-1.28f)
                arcTo(5f, 5f, 0f, false, false, 13f, 8.05f)
                arcToRelative(0.73f, 0.73f, 0f, true, false, -1.47f, 0f)
                arcToRelative(3.53f, 3.53f, 0f, true, true, -7.06f, 0f)
                curveToRelative(0f, -0.4f, -0.33f, -0.74f, -0.74f, -0.74f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(3f, 4.08f), end = Offset(7.76f, 15.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.73f, 7.31f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.33f, -0.73f, 0.74f)
                arcToRelative(5f, 5f, 0f, false, false, 4.27f, 4.94f)
                verticalLineToRelative(1.28f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, 1.46f, 0f)
                verticalLineToRelative(-1.28f)
                arcTo(5f, 5f, 0f, false, false, 13f, 8.05f)
                arcToRelative(0.73f, 0.73f, 0f, true, false, -1.47f, 0f)
                arcToRelative(3.53f, 3.53f, 0f, true, true, -7.06f, 0f)
                curveToRelative(0f, -0.4f, -0.33f, -0.74f, -0.74f, -0.74f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(4.25f, 0.07f), end = Offset(8.6f, 15.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineTo(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 2f)
                close()
            }
        }.build()
        return _Mic16!!
    }

@Suppress("ObjectPropertyName")
private var _Mic16: ImageVector? = null
