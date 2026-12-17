package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Campfire: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(180f, 108f)
                arcToRelative(52f, 52f, 0f, false, true, -52f, 52f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                curveToRelative(0f, -24f, -24f, -40f, -24f, -40f)
                reflectiveCurveToRelative(-24f, 16f, -24f, 40f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                arcToRelative(52f, 52f, 0f, false, true, -52f, -52f)
                curveToRelative(0f, -44f, 52f, -76f, 52f, -76f)
                reflectiveCurveTo(180f, 64f, 180f, 108f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 168f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, -60f)
                curveToRelative(0f, -47.92f, -53.53f, -81.41f, -55.81f, -82.81f)
                arcToRelative(8f, 8f, 0f, false, false, -8.38f, 0f)
                arcTo(156f, 156f, 0f, false, false, 96.24f, 48f)
                curveTo(77.77f, 67.13f, 68f, 87.9f, 68f, 108f)
                arcTo(60.07f, 60.07f, 0f, false, false, 128f, 168f)
                close()
                moveToRelative(-16f, -32f)
                curveToRelative(0f, -13.57f, 10f, -24.46f, 16f, -29.79f)
                curveToRelative(6f, 5.33f, 16f, 16.22f, 16f, 29.79f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                close()
                moveToRelative(16f, -94.34f)
                curveTo(139.74f, 50f, 172f, 76f, 172f, 108f)
                arcToRelative(43.83f, 43.83f, 0f, false, true, -12.09f, 30.24f)
                curveToRelative(0.05f, -0.74f, 0.09f, -1.49f, 0.09f, -2.24f)
                curveToRelative(0f, -28f, -26.44f, -45.91f, -27.56f, -46.66f)
                arcToRelative(8f, 8f, 0f, false, false, -8.88f, 0f)
                curveTo(122.44f, 90.09f, 96f, 108f, 96f, 136f)
                curveToRelative(0f, 0.75f, 0f, 1.5f, 0.09f, 2.24f)
                arcTo(43.83f, 43.83f, 0f, false, true, 84f, 108f)
                curveTo(84f, 76f, 116.27f, 50f, 128f, 41.66f)
                close()
                moveToRelative(95.62f, 184.76f)
                arcToRelative(8f, 8f, 0f, false, true, -10.05f, 5.2f)
                lineTo(128f, 204.39f)
                lineTo(42.43f, 231.62f)
                arcToRelative(8f, 8f, 0f, true, true, -4.85f, -15.25f)
                lineToRelative(64f, -20.37f)
                lineToRelative(-64f, -20.38f)
                arcToRelative(8f, 8f, 0f, true, true, 4.85f, -15.24f)
                lineTo(128f, 187.6f)
                lineToRelative(85.57f, -27.22f)
                arcToRelative(8f, 8f, 0f, true, true, 4.85f, 15.24f)
                lineToRelative(-64f, 20.38f)
                lineToRelative(64f, 20.37f)
                arcTo(8f, 8f, 0f, false, true, 223.62f, 226.42f)
                close()
            }
        }.build()
        return _Campfire!!
    }

@Suppress("ObjectPropertyName")
private var _Campfire: ImageVector? = null
