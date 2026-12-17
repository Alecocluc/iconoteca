package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Heartbeat: ImageVector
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
                moveTo(71.76f, 140f)
                horizontalLineTo(31.7f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -24f)
                horizontalLineTo(65.33f)
                lineTo(77.78f, 97.34f)
                arcToRelative(12f, 12f, 0f, false, true, 20f, 0f)
                lineToRelative(22f, 33f)
                lineToRelative(6f, -9f)
                arcToRelative(12f, 12f, 0f, false, true, 10f, -5.34f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 24f)
                horizontalLineToRelative(-17.6f)
                lineToRelative(-12.46f, 18.66f)
                arcToRelative(12f, 12f, 0f, false, true, -20f, 0f)
                lineToRelative(-22f, -33f)
                lineToRelative(-6f, 9f)
                arcTo(12f, 12f, 0f, false, true, 71.76f, 140f)
                close()
                moveTo(177.91f, 28f)
                curveToRelative(-20.12f, 0f, -38f, 7.93f, -50.07f, 21.56f)
                curveTo(115.74f, 35.93f, 97.89f, 28f, 77.76f, 28f)
                arcTo(66f, 66f, 0f, false, false, 12.07f, 86.68f)
                arcTo(12f, 12f, 0f, false, false, 36f, 89.32f)
                arcTo(42f, 42f, 0f, false, true, 77.76f, 52f)
                curveToRelative(17.83f, 0f, 32.75f, 9.4f, 38.95f, 24.54f)
                arcToRelative(12f, 12f, 0f, false, false, 22.25f, 0f)
                curveTo(145.16f, 61.4f, 160.08f, 52f, 177.91f, 52f)
                arcTo(42.08f, 42.08f, 0f, false, true, 220f, 94f)
                curveToRelative(0f, 29.42f, -25.86f, 57.77f, -47.56f, 76.36f)
                arcToRelative(329f, 329f, 0f, false, true, -44.58f, 31.81f)
                curveToRelative(-10.87f, -6.45f, -35.37f, -22f, -56.51f, -42.73f)
                arcToRelative(12f, 12f, 0f, true, false, -16.84f, 17.12f)
                curveToRelative(30.39f, 29.81f, 66.15f, 49.2f, 67.66f, 50f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, 11.39f, 0f)
                curveTo(138f, 224.14f, 244f, 166.34f, 244f, 94f)
                arcTo(66.12f, 66.12f, 0f, false, false, 177.91f, 28f)
                close()
            }
        }.build()
        return _Heartbeat!!
    }

@Suppress("ObjectPropertyName")
private var _Heartbeat: ImageVector? = null
