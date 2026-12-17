package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Mic24: ImageVector
    get() {
        if (_Mic24 != null) {
            return _Mic24!!
        }
        _Mic24 = ImageVector.Builder(
            name = "Mic24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(4.75f, 5.81f), end = Offset(12.11f, 23.18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19.25f, 11.74f)
                verticalLineToRelative(-0.12f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0.13f)
                verticalLineToRelative(0.7f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 4.8f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(5f, 5f, 0f, false, true, -4.8f, -5f)
                verticalLineToRelative(-0.63f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0.13f)
                verticalLineToRelative(0.74f)
                arcTo(7f, 7f, 0f, false, false, 11f, 19.21f)
                verticalLineToRelative(2.17f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, -0.13f)
                verticalLineToRelative(-2.04f)
                arcToRelative(7f, 7f, 0f, false, false, 6.25f, -6.96f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(6f, -1.18f), end = Offset(13.35f, 23.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                close()
            }
        }.build()
        return _Mic24!!
    }

@Suppress("ObjectPropertyName")
private var _Mic24: ImageVector? = null
