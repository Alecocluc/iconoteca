package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.EyeSlash: ImageVector
    get() {
        if (_EyeSlash != null) {
            return _EyeSlash!!
        }
        _EyeSlash = ImageVector.Builder(
            name = "EyeSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 56f)
                curveTo(48f, 56f, 16f, 128f, 16f, 128f)
                reflectiveCurveToRelative(32f, 72f, 112f, 72f)
                reflectiveCurveToRelative(112f, -72f, 112f, -72f)
                reflectiveCurveTo(208f, 56f, 128f, 56f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 128f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(61.32f, 66.55f)
                curveTo(25f, 88.84f, 9.38f, 123.2f, 8.69f, 124.76f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 6.5f)
                curveToRelative(0.35f, 0.79f, 8.82f, 19.57f, 27.65f, 38.4f)
                curveTo(61.43f, 194.74f, 93.12f, 208f, 128f, 208f)
                arcToRelative(127.11f, 127.11f, 0f, false, false, 52.07f, -10.83f)
                lineToRelative(22f, 24.21f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveToRelative(47.33f, 75.84f)
                lineToRelative(41.67f, 45.85f)
                arcToRelative(32f, 32f, 0f, false, true, -41.67f, -45.85f)
                close()
                moveTo(128f, 192f)
                curveToRelative(-30.78f, 0f, -57.67f, -11.19f, -79.93f, -33.25f)
                arcTo(133.16f, 133.16f, 0f, false, true, 25f, 128f)
                curveToRelative(4.69f, -8.79f, 19.66f, -33.39f, 47.35f, -49.38f)
                lineToRelative(18f, 19.75f)
                arcToRelative(48f, 48f, 0f, false, false, 63.66f, 70f)
                lineToRelative(14.73f, 16.2f)
                arcTo(112f, 112f, 0f, false, true, 128f, 192f)
                close()
                moveToRelative(6f, -95.43f)
                arcToRelative(8f, 8f, 0f, false, true, 3f, -15.72f)
                arcToRelative(48.16f, 48.16f, 0f, false, true, 38.77f, 42.64f)
                arcToRelative(8f, 8f, 0f, false, true, -7.22f, 8.71f)
                arcToRelative(6.39f, 6.39f, 0f, false, true, -0.75f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -7.26f)
                arcTo(32.09f, 32.09f, 0f, false, false, 134f, 96.57f)
                close()
                moveToRelative(113.28f, 34.69f)
                curveToRelative(-0.42f, 0.94f, -10.55f, 23.37f, -33.36f, 43.8f)
                arcToRelative(8f, 8f, 0f, true, true, -10.67f, -11.92f)
                arcTo(132.77f, 132.77f, 0f, false, false, 231.05f, 128f)
                arcToRelative(133.15f, 133.15f, 0f, false, false, -23.12f, -30.77f)
                curveTo(185.67f, 75.19f, 158.78f, 64f, 128f, 64f)
                arcToRelative(118.37f, 118.37f, 0f, false, false, -19.36f, 1.57f)
                arcTo(8f, 8f, 0f, true, true, 106f, 49.79f)
                arcTo(134f, 134f, 0f, false, true, 128f, 48f)
                curveToRelative(34.88f, 0f, 66.57f, 13.26f, 91.66f, 38.35f)
                curveToRelative(18.83f, 18.83f, 27.3f, 37.62f, 27.65f, 38.41f)
                arcTo(8f, 8f, 0f, false, true, 247.31f, 131.26f)
                close()
            }
        }.build()
        return _EyeSlash!!
    }

@Suppress("ObjectPropertyName")
private var _EyeSlash: ImageVector? = null
