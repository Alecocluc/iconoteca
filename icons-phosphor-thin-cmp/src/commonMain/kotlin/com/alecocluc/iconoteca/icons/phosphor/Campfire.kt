package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Campfire: ImageVector
    get() {
        if (_Campfire != null) {
            return _Campfire!!
        }
        _Campfire = ImageVector.Builder(
            name = "Campfire",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.81f, 225.21f)
                arcTo(4f, 4f, 0f, false, true, 216f, 228f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, -1.21f, -0.19f)
                lineTo(128f, 200.2f)
                lineTo(41.21f, 227.81f)
                arcTo(3.92f, 3.92f, 0f, false, true, 40f, 228f)
                arcToRelative(4f, 4f, 0f, false, true, -1.21f, -7.81f)
                lineToRelative(76f, -24.19f)
                lineToRelative(-76f, -24.19f)
                arcToRelative(4f, 4f, 0f, true, true, 2.42f, -7.62f)
                lineTo(128f, 191.8f)
                lineToRelative(86.79f, -27.61f)
                arcToRelative(4f, 4f, 0f, true, true, 2.42f, 7.62f)
                lineToRelative(-76f, 24.19f)
                lineToRelative(76f, 24.19f)
                arcTo(4f, 4f, 0f, false, true, 219.81f, 225.21f)
                close()
                moveTo(72f, 108f)
                curveToRelative(0f, -19f, 9.38f, -38.85f, 27.12f, -57.27f)
                arcTo(152f, 152f, 0f, false, true, 125.9f, 28.59f)
                arcToRelative(4f, 4f, 0f, false, true, 4.2f, 0f)
                arcToRelative(152f, 152f, 0f, false, true, 26.78f, 22.14f)
                curveTo(174.62f, 69.15f, 184f, 89f, 184f, 108f)
                arcToRelative(56f, 56f, 0f, false, true, -54.56f, 56f)
                curveToRelative(-0.48f, 0f, -1f, 0f, -1.44f, 0f)
                reflectiveCurveToRelative(-1f, 0f, -1.44f, 0f)
                arcTo(56f, 56f, 0f, false, true, 72f, 108f)
                close()
                moveToRelative(56f, 48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                curveToRelative(0f, -17.39f, -14.37f, -30.53f, -20f, -35f)
                curveToRelative(-5.63f, 4.48f, -20f, 17.62f, -20f, 35f)
                arcTo(20f, 20f, 0f, false, false, 128f, 156f)
                close()
                moveTo(80f, 108f)
                arcToRelative(48f, 48f, 0f, false, false, 23.28f, 41.13f)
                arcTo(27.83f, 27.83f, 0f, false, true, 100f, 136f)
                curveToRelative(0f, -25.84f, 24.73f, -42.63f, 25.78f, -43.33f)
                arcToRelative(4f, 4f, 0f, false, true, 4.44f, 0f)
                curveToRelative(1.05f, 0.7f, 25.78f, 17.49f, 25.78f, 43.33f)
                arcToRelative(27.83f, 27.83f, 0f, false, true, -3.28f, 13.13f)
                arcTo(48f, 48f, 0f, false, false, 176f, 108f)
                curveToRelative(0f, -36.37f, -38.49f, -64.76f, -48f, -71.21f)
                curveTo(118.5f, 43.25f, 80f, 71.68f, 80f, 108f)
                close()
            }
        }.build()
        return _Campfire!!
    }

@Suppress("ObjectPropertyName")
private var _Campfire: ImageVector? = null
