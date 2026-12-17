package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Mic28: ImageVector
    get() {
        if (_Mic28 != null) {
            return _Mic28!!
        }
        _Mic28 = ImageVector.Builder(
            name = "Mic28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(6f, 7.03f), end = Offset(15.09f, 27.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.02f, 13f)
                curveTo(6.46f, 13f, 6f, 13.46f, 6f, 14.02f)
                verticalLineToRelative(0.78f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 7.48f, 8.44f)
                verticalLineToRelative(2.74f)
                arcToRelative(1.02f, 1.02f, 0f, false, false, 2.04f, 0f)
                verticalLineToRelative(-2.74f)
                arcTo(8.5f, 8.5f, 0f, false, false, 23f, 14.8f)
                verticalLineToRelative(-0.78f)
                arcToRelative(1.02f, 1.02f, 0f, true, false, -2.05f, 0f)
                verticalLineToRelative(0.78f)
                arcToRelative(6.45f, 6.45f, 0f, true, true, -12.9f, 0f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -0.56f, -0.46f, -1.02f, -1.03f, -1.02f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(7.75f, -1.86f), end = Offset(17.25f, 28.11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 10f, 6.5f)
                verticalLineToRelative(8f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                verticalLineToRelative(-8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 14.5f, 2f)
                close()
            }
        }.build()
        return _Mic28!!
    }

@Suppress("ObjectPropertyName")
private var _Mic28: ImageVector? = null
