package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Egg: ImageVector
    get() {
        if (_Egg != null) {
            return _Egg!!
        }
        _Egg = ImageVector.Builder(
            name = "Egg",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 152f)
                arcToRelative(80f, 80f, 0f, false, true, -160f, 0f)
                curveTo(48f, 88f, 96f, 24f, 128f, 24f)
                reflectiveCurveTo(208f, 88f, 208f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.66f, 59.56f)
                curveTo(168.47f, 32.29f, 146.54f, 16f, 128f, 16f)
                reflectiveCurveTo(87.53f, 32.29f, 69.34f, 59.56f)
                curveTo(50.7f, 87.54f, 40f, 121.23f, 40f, 152f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                curveTo(216f, 121.23f, 205.3f, 87.54f, 186.66f, 59.56f)
                close()
                moveTo(128f, 224f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, -72f)
                curveToRelative(0f, -27.69f, 9.72f, -58.15f, 26.66f, -83.56f)
                curveTo(97.19f, 46.64f, 115.41f, 32f, 128f, 32f)
                reflectiveCurveToRelative(30.81f, 14.64f, 45.34f, 36.44f)
                curveTo(190.28f, 93.85f, 200f, 124.31f, 200f, 152f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 224f)
                close()
            }
        }.build()
        return _Egg!!
    }

@Suppress("ObjectPropertyName")
private var _Egg: ImageVector? = null
