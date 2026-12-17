package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Patient20: ImageVector
    get() {
        if (_Patient20 != null) {
            return _Patient20!!
        }
        _Patient20 = ImageVector.Builder(
            name = "Patient20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(8.29f, 2f), end = Offset(11.93f, 12.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8.5f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(8.43f, 9.47f), end = Offset(9.7f, 12.96f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 12.5f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(8.95f, 4.53f), end = Offset(10.99f, 7.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(1f, 0.01f), end = Offset(17.94f, 15.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 12f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.62f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(10f, 6.5f), end = Offset(11.49f, 20.81f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(4f, 12f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFB3E0FF), start = Offset(7.54f, 14.58f), end = Offset(7.65f, 16.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Patient20!!
    }

@Suppress("ObjectPropertyName")
private var _Patient20: ImageVector? = null
