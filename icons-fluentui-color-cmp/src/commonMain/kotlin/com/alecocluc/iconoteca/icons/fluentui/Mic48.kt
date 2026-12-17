package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Mic48: ImageVector
    get() {
        if (_Mic48 != null) {
            return _Mic48!!
        }
        _Mic48 = ImageVector.Builder(
            name = "Mic48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(10f, 13.27f), end = Offset(23.45f, 46.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(25f, 37.71f)
                arcToRelative(14f, 14f, 0f, false, false, 13f, -13.96f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(11.5f, 11.5f, 0f, true, true, -23f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 12.5f, 13.92f)
                verticalLineToRelative(5.08f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-5.04f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(12f, -2.36f), end = Offset(26.69f, 47.66f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _Mic48!!
    }

@Suppress("ObjectPropertyName")
private var _Mic48: ImageVector? = null
