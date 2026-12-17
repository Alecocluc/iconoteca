package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Document24: ImageVector
    get() {
        if (_Document24 != null) {
            return _Document24!!
        }
        _Document24 = ImageVector.Builder(
            name = "Document24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(15.2f, 2f), end = Offset(16.82f, 18.87f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 22f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9f)
                lineToRelative(-5f, -2f)
                lineToRelative(-2f, -5f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.36f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(20.67f, 2.63f), radius = 12.562f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(6f, 22f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9f)
                lineToRelative(-5f, -2f)
                lineToRelative(-2f, -5f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFFB3E0FF), start = Offset(16.49f, 4.92f), end = Offset(14.74f, 7.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 7.5f)
                verticalLineTo(2f)
                lineToRelative(7f, 7f)
                horizontalLineToRelative(-5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 13f, 7.5f)
                close()
            }
        }.build()
        return _Document24!!
    }

@Suppress("ObjectPropertyName")
private var _Document24: ImageVector? = null
