package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.EggCrack: ImageVector
    get() {
        if (_EggCrack != null) {
            return _EggCrack!!
        }
        _EggCrack = ImageVector.Builder(
            name = "EggCrack",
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
                curveToRelative(9.5f, 0f, 22.2f, 8.33f, 34.1f, 21.78f)
                lineTo(122f, 98.67f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, 13.09f)
                lineToRelative(24.6f, 6.15f)
                lineToRelative(-6.5f, 32.52f)
                arcToRelative(8f, 8f, 0f, false, false, 6.27f, 9.41f)
                arcTo(7.77f, 7.77f, 0f, false, false, 152f, 160f)
                arcToRelative(8f, 8f, 0f, false, false, 7.83f, -6.43f)
                lineToRelative(8f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -5.9f, -9.33f)
                lineToRelative(-19.16f, -4.79f)
                lineTo(172.1f, 66.6f)
                curveToRelative(0.42f, 0.61f, 0.83f, 1.22f, 1.24f, 1.84f)
                curveTo(190.28f, 93.85f, 200f, 124.31f, 200f, 152f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 224f)
                close()
            }
        }.build()
        return _EggCrack!!
    }

@Suppress("ObjectPropertyName")
private var _EggCrack: ImageVector? = null
