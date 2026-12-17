package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Horse: ImageVector
    get() {
        if (_Horse != null) {
            return _Horse!!
        }
        _Horse = ImageVector.Builder(
            name = "Horse",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 238.1f)
                lineToRelative(0f, -78.1f)
                lineToRelative(16f, 0f)
                lineToRelative(9.8f, 19.6f)
                curveToRelative(12.5f, 25.1f, 42.2f, 36.4f, 68.3f, 26f)
                curveToRelative(20.5f, -8.2f, 33.9f, -28f, 33.9f, -50.1f)
                lineTo(576f, 80f)
                curveToRelative(0f, -19.1f, -8.4f, -36.3f, -21.7f, -48f)
                lineToRelative(5.7f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                reflectiveCurveTo(568.8f, 0f, 560f, 0f)
                lineTo(448f, 0f)
                curveTo(377.3f, 0f, 320f, 57.3f, 320f, 128f)
                lineToRelative(-171.2f, 0f)
                curveTo(118.1f, 128f, 91.2f, 144.3f, 76.3f, 168.8f)
                curveTo(33.2f, 174.5f, 0f, 211.4f, 0f, 256f)
                lineToRelative(0f, 56f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -56f)
                curveToRelative(0f, -13.4f, 6.6f, -25.2f, 16.7f, -32.5f)
                curveToRelative(1.6f, 13f, 6.3f, 25.4f, 13.6f, 36.4f)
                lineToRelative(28.2f, 42.4f)
                curveToRelative(8.3f, 12.4f, 6.4f, 28.7f, -1.2f, 41.6f)
                curveToRelative(-16.5f, 28f, -20.6f, 62.2f, -10f, 93.9f)
                lineToRelative(17.5f, 52.4f)
                curveToRelative(4.4f, 13.1f, 16.6f, 21.9f, 30.4f, 21.9f)
                lineToRelative(33.7f, 0f)
                curveToRelative(21.8f, 0f, 37.3f, -21.4f, 30.4f, -42.1f)
                lineToRelative(-20.8f, -62.5f)
                curveToRelative(-2.1f, -6.4f, -0.5f, -13.4f, 4.3f, -18.2f)
                lineToRelative(12.7f, -12.7f)
                curveToRelative(13.2f, -13.2f, 20.6f, -31.1f, 20.6f, -49.7f)
                curveToRelative(0f, -2.3f, -0.1f, -4.6f, -0.3f, -6.9f)
                lineToRelative(84f, 24f)
                curveToRelative(4.1f, 1.2f, 8.2f, 2.1f, 12.3f, 2.8f)
                lineTo(320f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -164.3f)
                curveToRelative(19.2f, -19.2f, 31.5f, -45.7f, 32f, -75.7f)
                lineToRelative(0f, 0f)
                lineToRelative(0f, -1.9f)
                close()
                moveTo(496f, 64f)
                arcToRelative(16f, 16f, 0f, true, true, 0f, 32f)
                arcToRelative(16f, 16f, 0f, true, true, 0f, -32f)
                close()
            }
        }.build()
        return _Horse!!
    }

@Suppress("ObjectPropertyName")
private var _Horse: ImageVector? = null
