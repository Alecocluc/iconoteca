package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Patient24: ImageVector
    get() {
        if (_Patient24 != null) {
            return _Patient24!!
        }
        _Patient24 = ImageVector.Builder(
            name = "Patient24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(9.71f, 2f), end = Offset(14.26f, 15.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 4.25f)
                curveTo(20f, 3.01f, 19f, 2f, 17.75f, 2f)
                horizontalLineTo(6.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 4.26f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(16f)
                verticalLineTo(4.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(9.9f, 11.59f), end = Offset(11.5f, 16.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 15.5f)
                verticalLineToRelative(-3.25f)
                curveToRelative(0f, -0.65f, 0.5f, -1.18f, 1.12f, -1.25f)
                horizontalLineToRelative(5.63f)
                curveToRelative(0.65f, 0f, 1.18f, 0.49f, 1.24f, 1.12f)
                lineToRelative(0.01f, 0.13f)
                verticalLineToRelative(3.25f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(10.69f, 5.66f), end = Offset(13.24f, 9.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(0f, 1f), end = Offset(19.77f, 22.18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 15f)
                verticalLineToRelative(4.75f)
                curveTo(20f, 21f, 19f, 22f, 17.75f, 22f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.62f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(12f, 8.58f), end = Offset(13.53f, 25.33f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(20f, 15f)
                verticalLineToRelative(4.75f)
                curveTo(20f, 21f, 19f, 22f, 17.75f, 22f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFB3E0FF), start = Offset(8.92f, 17.62f), end = Offset(9.12f, 20.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.75f, 17.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-8.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(8.6f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _Patient24!!
    }

@Suppress("ObjectPropertyName")
private var _Patient24: ImageVector? = null
