package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.EggCrack: ImageVector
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
            ) {
                moveTo(190f, 57.34f)
                curveTo(171.06f, 29f, 147.88f, 12f, 128f, 12f)
                reflectiveCurveTo(84.94f, 29f, 66f, 57.34f)
                curveTo(46.94f, 86f, 36f, 120.46f, 36f, 152f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                curveTo(220f, 120.46f, 209.06f, 86f, 190f, 57.34f)
                close()
                moveTo(128f, 220f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, -68f, -68f)
                curveToRelative(0f, -61.12f, 46.19f, -116f, 68f, -116f)
                curveToRelative(7.59f, 0f, 18.13f, 6.65f, 28.64f, 17.88f)
                lineTo(119.05f, 96f)
                arcToRelative(12f, 12f, 0f, false, false, 6f, 19.63f)
                lineToRelative(20.9f, 5.23f)
                lineToRelative(-5.76f, 28.78f)
                arcToRelative(12f, 12f, 0f, false, false, 9.42f, 14.12f)
                arcTo(11.87f, 11.87f, 0f, false, false, 152f, 164f)
                arcToRelative(12f, 12f, 0f, false, false, 11.76f, -9.65f)
                lineToRelative(8f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -8.86f, -14f)
                lineToRelative(-12.74f, -3.19f)
                lineToRelative(21.4f, -24f)
                curveTo(185.2f, 94.34f, 196f, 122.44f, 196f, 152f)
                arcTo(68.07f, 68.07f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _EggCrack!!
    }

@Suppress("ObjectPropertyName")
private var _EggCrack: ImageVector? = null
