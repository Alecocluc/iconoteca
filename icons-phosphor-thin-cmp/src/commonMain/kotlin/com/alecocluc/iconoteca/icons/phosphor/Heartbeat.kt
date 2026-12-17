package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Heartbeat: ImageVector
    get() {
        if (_Heartbeat != null) {
            return _Heartbeat!!
        }
        _Heartbeat = ImageVector.Builder(
            name = "Heartbeat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 132f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(69.86f)
                lineToRelative(14.81f, -22.22f)
                arcToRelative(4f, 4f, 0f, false, true, 6.66f, 0f)
                lineToRelative(28.67f, 43f)
                lineToRelative(12.67f, -19f)
                arcTo(4f, 4f, 0f, false, true, 136f, 124f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(138.14f)
                lineToRelative(-14.81f, 22.22f)
                arcToRelative(4f, 4f, 0f, false, true, -6.66f, 0f)
                lineTo(88f, 111.21f)
                lineToRelative(-12.67f, 19f)
                arcTo(4f, 4f, 0f, false, true, 72f, 132f)
                close()
                moveTo(178f, 36f)
                curveToRelative(-21.44f, 0f, -39.92f, 10.19f, -50f, 27.07f)
                curveTo(117.92f, 46.19f, 99.44f, 36f, 78f, 36f)
                arcTo(58.07f, 58.07f, 0f, false, false, 20f, 94f)
                quadToRelative(0f, 1.06f, 0f, 2.13f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, -0.26f)
                curveToRelative(0f, -0.62f, 0f, -1.24f, 0f, -1.87f)
                arcTo(50.06f, 50.06f, 0f, false, true, 78f, 44f)
                curveToRelative(21.11f, 0f, 38.85f, 11.31f, 46.3f, 29.51f)
                arcToRelative(4f, 4f, 0f, false, false, 7.4f, 0f)
                curveTo(139.15f, 55.31f, 156.89f, 44f, 178f, 44f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, 50f, 50f)
                curveToRelative(0f, 58f, -86f, 109.46f, -100f, 117.42f)
                curveToRelative(-8.47f, -4.82f, -43.5f, -25.61f, -69.63f, -54.12f)
                arcToRelative(4f, 4f, 0f, false, false, -5.9f, 5.4f)
                curveToRelative(30.72f, 33.52f, 71.9f, 55.89f, 73.63f, 56.82f)
                arcToRelative(4f, 4f, 0f, false, false, 3.8f, 0f)
                arcToRelative(333.81f, 333.81f, 0f, false, false, 52.7f, -36.73f)
                curveTo(218f, 152.47f, 236f, 122.59f, 236f, 94f)
                arcTo(58.07f, 58.07f, 0f, false, false, 178f, 36f)
                close()
            }
        }.build()
        return _Heartbeat!!
    }

@Suppress("ObjectPropertyName")
private var _Heartbeat: ImageVector? = null
