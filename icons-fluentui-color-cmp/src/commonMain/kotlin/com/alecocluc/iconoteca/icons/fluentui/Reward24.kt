package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Reward24: ImageVector
    get() {
        if (_Reward24 != null) {
            return _Reward24!!
        }
        _Reward24 = ImageVector.Builder(
            name = "Reward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF1A7F7C), start = Offset(22f, 2.86f), end = Offset(14.97f, 10.31f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16f, 11.65f)
                lineToRelative(4.66f, -2.45f)
                arcTo(2.5f, 2.5f, 0f, false, false, 22f, 7f)
                verticalLineTo(3.75f)
                curveTo(22f, 2.78f, 21.22f, 2f, 20.25f, 2f)
                horizontalLineTo(16f)
                lineToRelative(-1f, 5f)
                lineToRelative(1f, 4.65f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF1A7F7C), start = Offset(2f, 4.6f), end = Offset(9.06f, 9.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 2f, 2f, 2.78f, 2f, 3.75f)
                verticalLineToRelative(3.24f)
                curveToRelative(0f, 0.93f, 0.52f, 1.78f, 1.34f, 2.21f)
                lineTo(8f, 11.65f)
                lineToRelative(1f, -4.66f)
                lineTo(8f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF76EB95), 1f to Color(0xFF1EC8B0), start = Offset(12f, 0.56f), end = Offset(15.64f, 12.41f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 11.65f)
                verticalLineTo(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(9.65f)
                lineToRelative(-3.19f, 1.67f)
                curveToRelative(-0.5f, 0.27f, -1.11f, 0.27f, -1.62f, 0f)
                lineTo(8f, 11.65f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-14.6063f, -23.0046f), radius = 55.8175f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 17f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
            }
        }.build()
        return _Reward24!!
    }

@Suppress("ObjectPropertyName")
private var _Reward24: ImageVector? = null
