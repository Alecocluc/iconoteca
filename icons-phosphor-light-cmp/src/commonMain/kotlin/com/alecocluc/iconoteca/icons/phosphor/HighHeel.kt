package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HighHeel: ImageVector
    get() {
        if (_HighHeel != null) {
            return _HighHeel!!
        }
        _HighHeel = ImageVector.Builder(
            name = "HighHeel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.53f, 166.14f)
                lineTo(179f, 154.53f)
                lineTo(68.24f, 43.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.67f, 0.19f)
                curveTo(37.92f, 67.62f, 26f, 97.47f, 26f, 128f)
                verticalLineToRelative(72f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(72f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(147.65f)
                arcToRelative(115f, 115f, 0f, false, true, 51.74f, 57.69f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 13f, 8.66f)
                horizontalLineTo(240f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineToRelative(-4.73f)
                arcTo(29.73f, 29.73f, 0f, false, false, 230.53f, 166.14f)
                close()
                moveTo(74f, 200f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(134.18f)
                arcTo(112.75f, 112.75f, 0f, false, true, 74f, 142f)
                close()
                moveToRelative(168f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(150.72f)
                arcToRelative(2f, 2f, 0f, false, true, -1.86f, -1.18f)
                arcToRelative(126.53f, 126.53f, 0f, false, false, -45.58f, -56.65f)
                arcToRelative(125.13f, 125.13f, 0f, false, false, -65.12f, -22f)
                curveTo(39.47f, 98.66f, 48.6f, 75.83f, 64.31f, 56.79f)
                lineTo(171.76f, 164.24f)
                arcToRelative(6f, 6f, 0f, false, false, 2.92f, 1.61f)
                lineToRelative(53.23f, 12f)
                arcTo(17.81f, 17.81f, 0f, false, true, 242f, 195.31f)
                close()
            }
        }.build()
        return _HighHeel!!
    }

@Suppress("ObjectPropertyName")
private var _HighHeel: ImageVector? = null
