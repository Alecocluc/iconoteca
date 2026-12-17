package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.YoutubeLogo: ImageVector
    get() {
        if (_YoutubeLogo != null) {
            return _YoutubeLogo!!
        }
        _YoutubeLogo = ImageVector.Builder(
            name = "YoutubeLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170.49f, 117.91f)
                lineToRelative(-56f, -36f)
                arcTo(12f, 12f, 0f, false, false, 96f, 92f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 18.49f, 10.09f)
                lineToRelative(56f, -36f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -20.18f)
                close()
                moveTo(120f, 142f)
                verticalLineTo(114f)
                lineToRelative(21.81f, 14f)
                close()
                moveToRelative(118.21f, -73.5f)
                arcToRelative(28.05f, 28.05f, 0f, false, false, -16.93f, -19.14f)
                curveTo(186.4f, 35.91f, 131.29f, 36f, 128f, 36f)
                reflectiveCurveToRelative(-58.4f, -0.09f, -93.28f, 13.38f)
                arcTo(28.05f, 28.05f, 0f, false, false, 17.79f, 68.52f)
                curveTo(15.15f, 78.72f, 12f, 97.32f, 12f, 128f)
                reflectiveCurveToRelative(3.15f, 49.28f, 5.79f, 59.48f)
                arcToRelative(28.05f, 28.05f, 0f, false, false, 16.93f, 19.14f)
                curveTo(68.21f, 219.55f, 120.36f, 220f, 127.37f, 220f)
                horizontalLineToRelative(1.26f)
                curveToRelative(7f, 0f, 59.16f, -0.45f, 92.65f, -13.38f)
                arcToRelative(28.05f, 28.05f, 0f, false, false, 16.93f, -19.14f)
                curveToRelative(2.64f, -10.2f, 5.79f, -28.8f, 5.79f, -59.48f)
                reflectiveCurveTo(240.85f, 78.72f, 238.21f, 68.52f)
                close()
                moveTo(215f, 181.46f)
                arcToRelative(4f, 4f, 0f, false, true, -2.34f, 2.77f)
                curveTo(182.78f, 195.76f, 132.27f, 196f, 128.32f, 196f)
                horizontalLineToRelative(-0.39f)
                curveToRelative(-0.53f, 0f, -53.64f, 0.17f, -84.56f, -11.77f)
                arcTo(4f, 4f, 0f, false, true, 41f, 181.46f)
                curveToRelative(-1.88f, -7.24f, -5f, -23.82f, -5f, -53.46f)
                reflectiveCurveToRelative(3.15f, -46.22f, 5f, -53.46f)
                arcToRelative(4f, 4f, 0f, false, true, 2.34f, -2.77f)
                curveTo(74.29f, 59.83f, 127.39f, 60f, 127.92f, 60f)
                horizontalLineToRelative(0.15f)
                curveToRelative(0.54f, 0f, 53.64f, -0.17f, 84.56f, 11.77f)
                arcTo(4f, 4f, 0f, false, true, 215f, 74.54f)
                curveToRelative(1.88f, 7.24f, 5f, 23.82f, 5f, 53.46f)
                reflectiveCurveTo(216.85f, 174.22f, 215f, 181.46f)
                close()
            }
        }.build()
        return _YoutubeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _YoutubeLogo: ImageVector? = null
