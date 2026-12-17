package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Gauge: ImageVector
    get() {
        if (_Gauge != null) {
            return _Gauge!!
        }
        _Gauge = ImageVector.Builder(
            name = "Gauge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(209.88f, 77.83f)
                arcTo(115.19f, 115.19f, 0f, false, false, 128f, 44f)
                horizontalLineToRelative(-0.41f)
                curveTo(63.85f, 44.22f, 12f, 96.76f, 12f, 161.13f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(160f)
                arcTo(115.25f, 115.25f, 0f, false, false, 209.88f, 77.83f)
                close()
                moveTo(220f, 180f)
                horizontalLineTo(127.32f)
                lineToRelative(46.44f, -65f)
                arcTo(12f, 12f, 0f, true, false, 154.24f, 101f)
                lineTo(97.82f, 180f)
                horizontalLineTo(36f)
                verticalLineTo(161.13f)
                curveToRelative(0f, -1.72f, 0f, -3.43f, 0.14f, -5.13f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(40.62f)
                curveToRelative(10.91f, -33.39f, 40f, -58.52f, 75.38f, -63.21f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(68.8f)
                arcTo(92f, 92f, 0f, false, true, 215.66f, 132f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(19.9f)
                curveToRelative(0.06f, 1.33f, 0.1f, 2.66f, 0.1f, 4f)
                close()
            }
        }.build()
        return _Gauge!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge: ImageVector? = null
