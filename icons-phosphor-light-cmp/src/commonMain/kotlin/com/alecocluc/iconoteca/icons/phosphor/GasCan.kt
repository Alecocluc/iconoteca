package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GasCan: ImageVector
    get() {
        if (_GasCan != null) {
            return _GasCan!!
        }
        _GasCan = ImageVector.Builder(
            name = "GasCan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 26f)
                horizontalLineTo(123.31f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -9.9f, 4.1f)
                lineTo(101.66f, 41.86f)
                lineTo(89.9f, 30.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 19.8f)
                lineTo(57.86f, 85.66f)
                lineTo(46.1f, 97.41f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -4.1f, 9.9f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 200f, 26f)
                close()
                moveTo(54.59f, 65.41f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.82f)
                lineToRelative(24f, -24f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineTo(93.17f, 50.34f)
                lineTo(66.34f, 77.17f)
                close()
                moveTo(202f, 216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(107.31f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, -1.41f)
                lineToRelative(16f, -16f)
                horizontalLineToRelative(0f)
                lineTo(105.9f, 54.59f)
                horizontalLineToRelative(0f)
                lineToRelative(16f, -16f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, -0.59f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(182f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 182f, 64f)
                close()
                moveToRelative(-2.4f, 60.8f)
                lineTo(138f, 156f)
                lineToRelative(41.6f, 31.2f)
                arcToRelative(6f, 6f, 0f, true, true, -7.2f, 9.6f)
                lineTo(128f, 163.5f)
                lineTo(83.6f, 196.8f)
                arcToRelative(6f, 6f, 0f, false, true, -7.2f, -9.6f)
                lineTo(118f, 156f)
                lineTo(76.4f, 124.8f)
                arcToRelative(6f, 6f, 0f, false, true, 7.2f, -9.6f)
                lineTo(128f, 148.5f)
                lineToRelative(44.4f, -33.3f)
                arcToRelative(6f, 6f, 0f, true, true, 7.2f, 9.6f)
                close()
            }
        }.build()
        return _GasCan!!
    }

@Suppress("ObjectPropertyName")
private var _GasCan: ImageVector? = null
