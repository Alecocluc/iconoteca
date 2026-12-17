package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Reward20: ImageVector
    get() {
        if (_Reward20 != null) {
            return _Reward20!!
        }
        _Reward20 = ImageVector.Builder(
            name = "Reward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF1A7F7C), start = Offset(17.03f, 3.61f), end = Offset(12.07f, 8.95f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(12.37f, 9.8f)
                lineToRelative(3.3f, -1.68f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.36f, -2.23f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.68f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3.14f)
                lineTo(12f, 6.5f)
                lineToRelative(0.37f, 3.3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF1A7F7C), start = Offset(3f, 4.83f), end = Offset(8f, 8.19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.61f, 3f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(6.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.36f, 2.04f)
                lineTo(7.63f, 9.8f)
                lineTo(8f, 6.5f)
                lineTo(7.61f, 3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF76EB95), 1f to Color(0xFF1EC8B0), start = Offset(10f, 2f), end = Offset(12.75f, 10.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 9.72f)
                verticalLineTo(3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6.74f)
                lineToRelative(-1.03f, 0.52f)
                lineTo(10f, 11f)
                lineTo(7.5f, 9.72f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-8.6269f, -14.5047f), radius = 39.0722f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 13.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
            }
        }.build()
        return _Reward20!!
    }

@Suppress("ObjectPropertyName")
private var _Reward20: ImageVector? = null
