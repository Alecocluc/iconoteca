package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Eye: ImageVector
    get() {
        if (_Eye != null) {
            return _Eye!!
        }
        _Eye = ImageVector.Builder(
            name = "Eye",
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
                moveTo(247.31f, 124.76f)
                curveToRelative(-0.35f, -0.79f, -8.82f, -19.58f, -27.65f, -38.41f)
                curveTo(194.57f, 61.26f, 162.88f, 48f, 128f, 48f)
                reflectiveCurveTo(61.43f, 61.26f, 36.34f, 86.35f)
                curveTo(17.51f, 105.18f, 9f, 124f, 8.69f, 124.76f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 6.5f)
                curveToRelative(0.35f, 0.79f, 8.82f, 19.57f, 27.65f, 38.4f)
                curveTo(61.43f, 194.74f, 93.12f, 208f, 128f, 208f)
                reflectiveCurveToRelative(66.57f, -13.26f, 91.66f, -38.34f)
                curveToRelative(18.83f, -18.83f, 27.3f, -37.61f, 27.65f, -38.4f)
                arcTo(8f, 8f, 0f, false, false, 247.31f, 124.76f)
                close()
                moveTo(128f, 192f)
                curveToRelative(-30.78f, 0f, -57.67f, -11.19f, -79.93f, -33.25f)
                arcTo(133.47f, 133.47f, 0f, false, true, 25f, 128f)
                arcTo(133.33f, 133.33f, 0f, false, true, 48.07f, 97.25f)
                curveTo(70.33f, 75.19f, 97.22f, 64f, 128f, 64f)
                reflectiveCurveToRelative(57.67f, 11.19f, 79.93f, 33.25f)
                arcTo(133.46f, 133.46f, 0f, false, true, 231.05f, 128f)
                curveTo(223.84f, 141.46f, 192.43f, 192f, 128f, 192f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(48f, 48f, 0f, true, false, 48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 160f)
                close()
            }
        }.build()
        return _Eye!!
    }

@Suppress("ObjectPropertyName")
private var _Eye: ImageVector? = null
