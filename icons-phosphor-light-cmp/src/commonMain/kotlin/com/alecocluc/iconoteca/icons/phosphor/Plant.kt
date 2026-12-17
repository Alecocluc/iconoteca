package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Plant: ImageVector
    get() {
        if (_Plant != null) {
            return _Plant!!
        }
        _Plant = ImageVector.Builder(
            name = "Plant",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245.63f, 40f)
                arcTo(6f, 6f, 0f, false, false, 240f, 34.37f)
                curveToRelative(-51f, -3f, -91.88f, 12.42f, -109.35f, 41.26f)
                curveToRelative(-11.63f, 19.21f, -11.38f, 42.68f, 0.53f, 65f)
                arcToRelative(69.42f, 69.42f, 0f, false, false, -15.48f, 30.59f)
                lineTo(95.9f, 151.41f)
                curveToRelative(8.15f, -16.1f, 8.1f, -32.95f, -0.32f, -46.85f)
                curveTo(82.77f, 83.41f, 53f, 72.07f, 15.9f, 74.27f)
                arcToRelative(6f, 6f, 0f, false, false, -5.63f, 5.64f)
                curveTo(8.09f, 117f, 19.41f, 146.77f, 40.56f, 159.58f)
                arcTo(43.75f, 43.75f, 0f, false, false, 63.44f, 166f)
                arcToRelative(53.17f, 53.17f, 0f, false, false, 24f, -6f)
                lineTo(114f, 186.48f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(186.51f)
                arcTo(57.55f, 57.55f, 0f, false, true, 139.76f, 149f)
                curveToRelative(11.21f, 5.93f, 22.72f, 8.91f, 33.82f, 8.91f)
                arcToRelative(58.9f, 58.9f, 0f, false, false, 30.79f, -8.57f)
                curveTo(233.21f, 131.89f, 248.63f, 91f, 245.63f, 40f)
                close()
                moveTo(46.78f, 149.31f)
                curveTo(30.47f, 139.44f, 21.39f, 116f, 22f, 86f)
                curveToRelative(30f, -0.65f, 53.41f, 8.44f, 63.28f, 24.75f)
                curveToRelative(5.68f, 9.37f, 6.16f, 20.38f, 1.54f, 31.59f)
                lineTo(60.24f, 115.75f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, 8.49f)
                lineToRelative(26.62f, 26.61f)
                curveTo(67.16f, 155.47f, 56.15f, 155f, 46.78f, 149.31f)
                close()
                moveToRelative(151.38f, -10.22f)
                curveToRelative(-14.74f, 8.92f, -32.14f, 9.18f, -49.67f, 0.9f)
                lineToRelative(55.76f, -55.75f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, -8.49f)
                lineTo(140f, 131.51f)
                curveToRelative(-8.28f, -17.53f, -8f, -34.93f, 0.9f, -49.66f)
                curveToRelative(14.52f, -24f, 49.06f, -37.18f, 93f, -35.75f)
                curveTo(235.33f, 90f, 222.14f, 124.56f, 198.16f, 139.09f)
                close()
            }
        }.build()
        return _Plant!!
    }

@Suppress("ObjectPropertyName")
private var _Plant: ImageVector? = null
