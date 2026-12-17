package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Patient32: ImageVector
    get() {
        if (_Patient32 != null) {
            return _Patient32!!
        }
        _Patient32 = ImageVector.Builder(
            name = "Patient32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(12.86f, 2f), end = Offset(19.38f, 20.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 5.5f)
                verticalLineTo(21f)
                horizontalLineToRelative(22f)
                verticalLineTo(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 23.5f, 2f)
                horizontalLineToRelative(-15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(12.85f, 15.8f), end = Offset(14.79f, 21.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 21f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineTo(10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(13.9f, 7.06f), end = Offset(17.98f, 13.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 10f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(-0.5f, 0.02f), end = Offset(27.77f, 29.18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23.5f, 30f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(20f)
                horizontalLineTo(5f)
                verticalLineToRelative(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.5f, 30f)
                horizontalLineToRelative(15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.62f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(16f, 10.83f), end = Offset(18.27f, 34.73f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(23.5f, 30f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(20f)
                horizontalLineTo(5f)
                verticalLineToRelative(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.5f, 30f)
                horizontalLineToRelative(15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFB3E0FF), start = Offset(11.69f, 24.15f), end = Offset(11.94f, 28.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _Patient32!!
    }

@Suppress("ObjectPropertyName")
private var _Patient32: ImageVector? = null
