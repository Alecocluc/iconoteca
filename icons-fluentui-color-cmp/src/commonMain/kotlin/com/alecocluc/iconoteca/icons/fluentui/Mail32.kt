package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Mail32: ImageVector
    get() {
        if (_Mail32 != null) {
            return _Mail32!!
        }
        _Mail32 = ImageVector.Builder(
            name = "Mail32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF367AF2)),
            ) {
                moveTo(2f, 10f)
                verticalLineToRelative(12.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(10f)
                lineToRelative(-13.53f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(2f, 10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.2f to Color(0x000094F0), 0.43f to Color(0xFF0094F0), start = Offset(19.55f, 13.33f), end = Offset(26.86f, 27.87f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 10f)
                verticalLineToRelative(12.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(10f)
                lineToRelative(-13.53f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(2f, 10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.19f to Color(0x000094F0), 0.43f to Color(0xFF0094F0), start = Offset(12f, 11.79f), end = Offset(4.91f, 28.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 10f)
                verticalLineToRelative(12.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(10f)
                lineToRelative(-13.53f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(2f, 10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x002764E7), 1f to Color(0xFF2764E7), start = Offset(23.38f, 20.14f), end = Offset(24.53f, 28.58f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(2f, 10f)
                verticalLineToRelative(12.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(10f)
                lineToRelative(-13.53f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(2f, 10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(20.33f, 12.09f), end = Offset(22.43f, 29.25f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(2f, 10f)
                verticalLineToRelative(12.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(10f)
                lineToRelative(-13.53f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(2f, 10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 0.46f to Color(0xFF29C3FF), 1f to Color(0xFF4894FE), start = Offset(10.32f, 0.98f), end = Offset(18.9f, 23.44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(1.09f)
                lineToRelative(13.53f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                lineTo(30f, 10.58f)
                verticalLineTo(9.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-19f)
                close()
            }
        }.build()
        return _Mail32!!
    }

@Suppress("ObjectPropertyName")
private var _Mail32: ImageVector? = null
