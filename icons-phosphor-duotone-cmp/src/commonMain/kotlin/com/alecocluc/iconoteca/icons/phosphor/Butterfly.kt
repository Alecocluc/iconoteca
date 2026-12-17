package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Butterfly: ImageVector
    get() {
        if (_Butterfly != null) {
            return _Butterfly!!
        }
        _Butterfly = ImageVector.Builder(
            name = "Butterfly",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(225.12f, 119.71f)
                curveToRelative(-7.86f, 30.94f, -29.31f, 32.71f, -37.36f, 32.23f)
                horizontalLineToRelative(-1f)
                arcTo(36f, 36f, 0f, true, true, 128f, 180f)
                arcToRelative(36f, 36f, 0f, true, true, -58.72f, -28.06f)
                horizontalLineToRelative(-1f)
                curveToRelative(-8f, 0.48f, -29.5f, -1.29f, -37.36f, -32.23f)
                curveTo(22.79f, 87.84f, 15.78f, 48f, 47.07f, 48f)
                reflectiveCurveTo(128f, 95.8f, 128f, 127.67f)
                curveTo(128f, 95.8f, 177.64f, 48f, 208.93f, 48f)
                reflectiveCurveTo(233.21f, 87.84f, 225.12f, 119.71f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.7f, 50.48f)
                curveTo(229f, 45.7f, 221.84f, 40f, 209f, 40f)
                curveToRelative(-16.85f, 0f, -38.46f, 11.28f, -57.81f, 30.16f)
                arcTo(140.07f, 140.07f, 0f, false, false, 136f, 87.53f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(87.53f)
                arcToRelative(140.07f, 140.07f, 0f, false, false, -15.15f, -17.37f)
                curveTo(85.49f, 51.28f, 63.88f, 40f, 47f, 40f)
                curveTo(34.16f, 40f, 27f, 45.7f, 23.3f, 50.48f)
                curveToRelative(-6.82f, 8.77f, -12.18f, 24.08f, -0.21f, 71.2f)
                curveToRelative(6.05f, 23.83f, 19.51f, 33f, 30.63f, 36.42f)
                arcTo(44f, 44f, 0f, false, false, 128f, 205.27f)
                arcToRelative(44f, 44f, 0f, false, false, 74.28f, -47.17f)
                curveToRelative(11.12f, -3.4f, 24.57f, -12.59f, 30.63f, -36.42f)
                curveTo(239.63f, 95.24f, 244.85f, 66.1f, 232.7f, 50.48f)
                close()
                moveTo(92f, 208f)
                arcTo(28.12f, 28.12f, 0f, false, true, 88.86f, 152f)
                arcToRelative(8f, 8f, 0f, true, false, -1.76f, -15.9f)
                arcTo(43.64f, 43.64f, 0f, false, false, 66.36f, 144f)
                curveToRelative(-8.43f, 0.09f, -22f, -3.57f, -27.76f, -26.26f)
                curveTo(35.72f, 106.39f, 27f, 71.86f, 35.94f, 60.3f)
                curveTo(37.37f, 58.46f, 40.09f, 56f, 47f, 56f)
                curveToRelative(27.27f, 0f, 73f, 44.88f, 73f, 71.67f)
                verticalLineTo(180f)
                arcTo(28f, 28f, 0f, false, true, 92f, 208f)
                close()
                moveTo(217.4f, 117.74f)
                curveToRelative(-5.77f, 22.69f, -19.33f, 26.34f, -27.77f, 26.26f)
                arcToRelative(43.6f, 43.6f, 0f, false, false, -20.74f, -7.95f)
                arcToRelative(8f, 8f, 0f, true, false, -1.76f, 15.9f)
                arcTo(28.11f, 28.11f, 0f, true, true, 136f, 180f)
                verticalLineTo(127.67f)
                curveTo(136f, 100.88f, 181.69f, 56f, 209f, 56f)
                curveToRelative(6.95f, 0f, 9.66f, 2.46f, 11.1f, 4.3f)
                curveTo(229.05f, 71.86f, 220.28f, 106.39f, 217.4f, 117.74f)
                close()
            }
        }.build()
        return _Butterfly!!
    }

@Suppress("ObjectPropertyName")
private var _Butterfly: ImageVector? = null
