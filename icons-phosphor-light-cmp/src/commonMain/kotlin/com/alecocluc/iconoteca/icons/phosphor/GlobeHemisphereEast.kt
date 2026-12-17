package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GlobeHemisphereEast: ImageVector
    get() {
        if (_GlobeHemisphereEast != null) {
            return _GlobeHemisphereEast!!
        }
        _GlobeHemisphereEast = ImageVector.Builder(
            name = "GlobeHemisphereEast",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(89.53f, 89.53f, 0f, false, true, 50f, 15.2f)
                verticalLineTo(74f)
                arcToRelative(2f, 2f, 0f, false, true, -0.48f, 1.31f)
                lineTo(155.35f, 101f)
                arcToRelative(2f, 2f, 0f, false, true, -1.25f, 0.68f)
                lineTo(122.63f, 106f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, -0.36f)
                lineToRelative(-0.24f, -0.16f)
                lineToRelative(-19.7f, -12.89f)
                arcToRelative(14f, 14f, 0f, false, false, -19.71f, 3.64f)
                lineToRelative(-21f, 31.3f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -2.36f, 7.71f)
                lineTo(58f, 171.45f)
                arcToRelative(2f, 2f, 0f, false, true, -0.9f, 1.66f)
                lineToRelative(-5f, 3.27f)
                arcTo(90f, 90f, 0f, false, true, 128f, 38f)
                close()
                moveTo(59.28f, 186.05f)
                lineToRelative(4.43f, -2.9f)
                arcTo(14f, 14f, 0f, false, false, 70f, 171.52f)
                lineToRelative(0.21f, -36.23f)
                arcToRelative(2.05f, 2.05f, 0f, false, true, 0.33f, -1.1f)
                lineToRelative(21f, -31.3f)
                arcToRelative(2f, 2f, 0f, false, true, 1.31f, -0.86f)
                arcToRelative(2f, 2f, 0f, false, true, 1.52f, 0.35f)
                lineToRelative(0.24f, 0.16f)
                lineToRelative(19.7f, 12.89f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, 10f, 2.44f)
                lineToRelative(31.47f, -4.26f)
                arcToRelative(14f, 14f, 0f, false, false, 8.73f, -4.74f)
                lineToRelative(22.17f, -25.76f)
                arcTo(14f, 14f, 0f, false, false, 190f, 74f)
                verticalLineTo(62.82f)
                arcToRelative(89.91f, 89.91f, 0f, false, true, 22.68f, 95.67f)
                lineToRelative(-18.4f, -16.82f)
                arcToRelative(14f, 14f, 0f, false, false, -14.82f, -2.6f)
                lineTo(149f, 151.73f)
                arcToRelative(14.11f, 14.11f, 0f, false, false, -8.48f, 10.89f)
                lineToRelative(-2.38f, 16.19f)
                arcToRelative(14f, 14f, 0f, false, false, 10.3f, 15.58f)
                lineTo(169.9f, 200f)
                arcToRelative(2.09f, 2.09f, 0f, false, true, 0.91f, 0.53f)
                lineToRelative(4.18f, 4.18f)
                arcTo(89.86f, 89.86f, 0f, false, true, 59.28f, 186.05f)
                close()
                moveTo(184.9f, 197.68f)
                lineToRelative(-5.59f, -5.61f)
                arcToRelative(14f, 14f, 0f, false, false, -6.36f, -3.65f)
                lineToRelative(-21.46f, -5.63f)
                arcToRelative(2f, 2f, 0f, false, true, -1.47f, -2.23f)
                lineToRelative(2.39f, -16.19f)
                arcToRelative(2f, 2f, 0f, false, true, 1.21f, -1.56f)
                lineToRelative(30.45f, -12.66f)
                arcToRelative(2f, 2f, 0f, false, true, 2.12f, 0.37f)
                lineToRelative(21.36f, 19.54f)
                arcTo(90.79f, 90.79f, 0f, false, true, 184.9f, 197.68f)
                close()
            }
        }.build()
        return _GlobeHemisphereEast!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeHemisphereEast: ImageVector? = null
