package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Boat: ImageVector
    get() {
        if (_Boat != null) {
            return _Boat!!
        }
        _Boat = ImageVector.Builder(
            name = "Boat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.43f, 112.53f)
                lineTo(206f, 107.71f)
                verticalLineTo(56f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(134f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 56f)
                verticalLineToRelative(51.71f)
                lineToRelative(-14.43f, 4.82f)
                arcTo(14f, 14f, 0f, false, false, 26f, 125.82f)
                verticalLineTo(160.1f)
                arcToRelative(6.07f, 6.07f, 0f, false, false, 0.23f, 1.64f)
                curveToRelative(15.41f, 54f, 84.84f, 72.7f, 98.6f, 75.9f)
                arcToRelative(14.14f, 14.14f, 0f, false, false, 6.34f, 0f)
                curveToRelative(13.76f, -3.2f, 83.19f, -21.88f, 98.6f, -75.9f)
                arcToRelative(6.07f, 6.07f, 0f, false, false, 0.23f, -1.64f)
                verticalLineTo(125.82f)
                arcTo(14f, 14f, 0f, false, false, 220.43f, 112.53f)
                close()
                moveTo(62f, 56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(47.7f)
                lineTo(129.9f, 82.31f)
                arcToRelative(6f, 6f, 0f, false, false, -3.8f, 0f)
                lineTo(62f, 103.7f)
                close()
                moveTo(218f, 159.24f)
                curveToRelative(-5.87f, 19.62f, -21f, 36.3f, -45f, 49.56f)
                arcTo(183.74f, 183.74f, 0f, false, true, 128.45f, 226f)
                arcToRelative(2f, 2f, 0f, false, true, -0.9f, 0f)
                arcTo(183.74f, 183.74f, 0f, false, true, 83f, 208.8f)
                curveToRelative(-24f, -13.26f, -39.11f, -29.94f, -45f, -49.56f)
                verticalLineTo(125.82f)
                arcToRelative(2f, 2f, 0f, false, true, 1.37f, -1.91f)
                lineTo(122f, 96.33f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(96.33f)
                lineToRelative(82.63f, 27.58f)
                arcToRelative(2f, 2f, 0f, false, true, 1.37f, 1.91f)
                close()
            }
        }.build()
        return _Boat!!
    }

@Suppress("ObjectPropertyName")
private var _Boat: ImageVector? = null
