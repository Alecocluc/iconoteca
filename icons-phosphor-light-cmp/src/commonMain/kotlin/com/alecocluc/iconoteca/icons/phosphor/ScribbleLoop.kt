package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ScribbleLoop: ImageVector
    get() {
        if (_ScribbleLoop != null) {
            return _ScribbleLoop!!
        }
        _ScribbleLoop = ImageVector.Builder(
            name = "ScribbleLoop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244.45f, 156f)
                curveToRelative(-1.32f, -1.46f, -24.27f, -26.42f, -61.37f, -40.5f)
                curveToRelative(-1.5f, -18.49f, -8.13f, -35.31f, -19f, -48f)
                curveTo(149.74f, 50.8f, 129f, 42f, 104f, 42f)
                curveTo(53.49f, 42f, 20.5f, 87.38f, 19.12f, 89.31f)
                arcToRelative(6f, 6f, 0f, true, false, 9.76f, 7f)
                curveTo(29.18f, 95.87f, 59.75f, 54f, 104f, 54f)
                curveToRelative(21.37f, 0f, 39f, 7.35f, 50.93f, 21.27f)
                curveToRelative(8.26f, 9.62f, 13.64f, 22.14f, 15.62f, 36.06f)
                arcToRelative(139f, 139f, 0f, false, false, -38f, -5.33f)
                curveToRelative(-25.58f, 0f, -47f, 6.65f, -62f, 19.22f)
                curveToRelative(-13.1f, 11f, -20.62f, 26.34f, -20.62f, 42f)
                arcToRelative(45.65f, 45.65f, 0f, false, false, 13.28f, 32.64f)
                curveTo(72.56f, 209.12f, 85.47f, 214f, 100.6f, 214f)
                curveToRelative(51.73f, 0f, 80.55f, -43.09f, 82.68f, -85.38f)
                curveToRelative(32.05f, 13.49f, 52f, 35.09f, 52.27f, 35.4f)
                arcToRelative(6f, 6f, 0f, false, false, 8.9f, -8f)
                close()
                moveTo(153f, 177.53f)
                curveTo(143.92f, 188.69f, 127.44f, 202f, 100.6f, 202f)
                curveTo(82f, 202f, 62f, 191.12f, 62f, 167.25f)
                curveTo(62f, 143.53f, 84.09f, 118f, 132.6f, 118f)
                arcToRelative(126.74f, 126.74f, 0f, false, true, 38.8f, 6.22f)
                curveTo(171.26f, 143.94f, 164.58f, 163.34f, 153f, 177.53f)
                close()
            }
        }.build()
        return _ScribbleLoop!!
    }

@Suppress("ObjectPropertyName")
private var _ScribbleLoop: ImageVector? = null
