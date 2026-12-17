package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Fish: ImageVector
    get() {
        if (_Fish != null) {
            return _Fish!!
        }
        _Fish = ImageVector.Builder(
            name = "Fish",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 76f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 172f, 76f)
                close()
                moveToRelative(63.64f, 13.45f)
                curveToRelative(-1.79f, 28f, -10.08f, 51.53f, -24.64f, 70f)
                curveToRelative(-21.14f, 26.86f, -54.44f, 41.69f, -99.06f, 44.16f)
                lineTo(91f, 249f)
                arcToRelative(12f, 12f, 0f, false, true, -10.89f, 7f)
                quadToRelative(-0.41f, 0f, -0.81f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -10.66f, -8.44f)
                lineToRelative(-14.16f, -46f)
                lineToRelative(-46f, -14.19f)
                arcTo(12f, 12f, 0f, false, true, 7f, 165f)
                lineToRelative(45.4f, -20.92f)
                curveTo(54.85f, 99.44f, 69.7f, 66.14f, 96.56f, 45f)
                curveToRelative(18.49f, -14.56f, 42f, -22.84f, 70f, -24.64f)
                arcTo(189.64f, 189.64f, 0f, false, true, 216.69f, 24f)
                arcTo(20f, 20f, 0f, false, true, 232f, 39.31f)
                arcTo(189.6f, 189.6f, 0f, false, true, 235.64f, 89.45f)
                close()
                moveToRelative(-84.11f, 82.8f)
                arcToRelative(57.12f, 57.12f, 0f, false, true, -11.13f, -8.65f)
                arcToRelative(55.81f, 55.81f, 0f, false, true, -15.9f, -32.1f)
                arcToRelative(55.81f, 55.81f, 0f, false, true, -32.1f, -15.9f)
                arcToRelative(56.93f, 56.93f, 0f, false, true, -8.63f, -11.13f)
                quadToRelative(-7f, 20.48f, -7.7f, 47.69f)
                arcToRelative(12f, 12f, 0f, false, true, -7f, 10.61f)
                lineTo(45.51f, 173.64f)
                lineToRelative(22.1f, 6.82f)
                arcToRelative(12f, 12f, 0f, false, true, 7.93f, 7.94f)
                lineToRelative(6.8f, 22.09f)
                lineTo(93.23f, 186.9f)
                arcToRelative(12f, 12f, 0f, false, true, 10.61f, -7f)
                quadTo(131f, 179.29f, 151.53f, 172.25f)
                close()
                moveTo(209.07f, 46.93f)
                curveToRelative(-14.71f, -2.84f, -63.85f, -9.68f, -97.67f, 16.93f)
                arcTo(77f, 77f, 0f, false, false, 100f, 74.9f)
                arcToRelative(32f, 32f, 0f, false, false, 35f, 32.95f)
                arcToRelative(12f, 12f, 0f, false, true, 13.09f, 13.09f)
                arcToRelative(32f, 32f, 0f, false, false, 33f, 35f)
                arcToRelative(76.69f, 76.69f, 0f, false, false, 11f, -11.35f)
                curveTo(218.76f, 110.81f, 211.91f, 61.65f, 209.07f, 46.93f)
                close()
            }
        }.build()
        return _Fish!!
    }

@Suppress("ObjectPropertyName")
private var _Fish: ImageVector? = null
