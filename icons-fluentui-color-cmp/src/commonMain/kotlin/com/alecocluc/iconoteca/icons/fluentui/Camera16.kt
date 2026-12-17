package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Camera16: ImageVector
    get() {
        if (_Camera16 != null) {
            return _Camera16!!
        }
        _Camera16 = ImageVector.Builder(
            name = "Camera16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(0.1269f, 2.7324f), radius = 17.648f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.28f, 2.83f)
                curveToRelative(0.25f, -0.5f, 0.77f, -0.83f, 1.34f, -0.83f)
                horizontalLineToRelative(2.76f)
                curveToRelative(0.57f, 0f, 1.09f, 0.32f, 1.34f, 0.83f)
                lineTo(11.31f, 4f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(0.7f)
                lineToRelative(0.58f, -1.17f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF312A9A), 1f to Color(0x00312A9A), center = Offset(9.5f, 9f), radius = 4.0311f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(5.28f, 2.83f)
                curveToRelative(0.25f, -0.5f, 0.77f, -0.83f, 1.34f, -0.83f)
                horizontalLineToRelative(2.76f)
                curveToRelative(0.57f, 0f, 1.09f, 0.32f, 1.34f, 0.83f)
                lineTo(11.31f, 4f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(0.7f)
                lineToRelative(0.58f, -1.17f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFDECBFF), start = Offset(6.13f, 5f), end = Offset(9.13f, 12.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 11f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.24f to Color(0xFF3BD5FF), 1f to Color(0xFF2052CB), center = Offset(5.3347f, 4.9969f), radius = 5.6765f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF08AF4), 1f to Color(0xFFF462AB), start = Offset(11f, 5.5f), end = Offset(13f, 7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Camera16!!
    }

@Suppress("ObjectPropertyName")
private var _Camera16: ImageVector? = null
