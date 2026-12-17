package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DocumentAdd24: ImageVector
    get() {
        if (_DocumentAdd24 != null) {
            return _DocumentAdd24!!
        }
        _DocumentAdd24 = ImageVector.Builder(
            name = "DocumentAdd24",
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
                fill = Brush.radialGradient(0.54f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(7.33f, 19f), radius = 8f, tileMode = TileMode.Clamp),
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
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(1.39f, 14.06f), end = Offset(8.98f, 21.95f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(4.31f, 14.71f), end = Offset(6.46f, 22.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentAdd24: ImageVector? = null
