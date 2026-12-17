package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Mail16: ImageVector
    get() {
        if (_Mail16 != null) {
            return _Mail16!!
        }
        _Mail16 = ImageVector.Builder(
            name = "Mail16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF367AF2)),
            ) {
                moveTo(14f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.23f to Color(0x000094F0), 0.43f to Color(0xFF0094F0), start = Offset(9.52f, 6.57f), end = Offset(13.03f, 12.81f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.23f to Color(0x000094F0), 0.43f to Color(0xFF0094F0), start = Offset(6.29f, 5.84f), end = Offset(2.39f, 13.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x002764E7), 1f to Color(0xFF2764E7), start = Offset(11.16f, 9.77f), end = Offset(11.76f, 13.73f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(14f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(9.86f, 5.98f), end = Offset(10.94f, 14.03f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(14f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 0.46f to Color(0xFF29C3FF), 1f to Color(0xFF4894FE), start = Offset(5.56f, 0.51f), end = Offset(12.32f, 12.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.84f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineTo(14f, 5.84f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _Mail16!!
    }

@Suppress("ObjectPropertyName")
private var _Mail16: ImageVector? = null
