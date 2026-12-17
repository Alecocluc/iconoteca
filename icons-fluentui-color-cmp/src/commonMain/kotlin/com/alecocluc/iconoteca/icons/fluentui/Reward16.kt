package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Reward16: ImageVector
    get() {
        if (_Reward16 != null) {
            return _Reward16!!
        }
        _Reward16 = ImageVector.Builder(
            name = "Reward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF1A7F7C), start = Offset(14f, 2.53f), end = Offset(9.64f, 7.31f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10f, 8f)
                lineToRelative(3.3f, -2.06f)
                curveToRelative(0.43f, -0.27f, 0.7f, -0.75f, 0.7f, -1.27f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(10f)
                lineToRelative(-0.5f, 3f)
                lineToRelative(0.5f, 3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF1A7F7C), start = Offset(2f, 3.62f), end = Offset(6.45f, 6.66f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 2f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(1.17f)
                curveToRelative(0f, 0.52f, 0.27f, 1f, 0.7f, 1.27f)
                lineTo(6f, 8f)
                lineToRelative(0.5f, -3f)
                lineTo(6f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF76EB95), 1f to Color(0xFF1EC8B0), start = Offset(8f, 1.13f), end = Offset(10.57f, 8.03f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                horizontalLineTo(6f)
                verticalLineToRelative(6f)
                lineToRelative(1.2f, 0.75f)
                curveToRelative(0.5f, 0.3f, 1.1f, 0.3f, 1.6f, 0f)
                lineTo(10f, 8f)
                verticalLineTo(2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-7.9681f, -13.0078f), radius = 33.4905f, tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 11f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _Reward16!!
    }

@Suppress("ObjectPropertyName")
private var _Reward16: ImageVector? = null
