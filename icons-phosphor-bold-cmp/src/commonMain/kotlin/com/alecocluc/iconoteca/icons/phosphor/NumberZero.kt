package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberZero: ImageVector
    get() {
        if (_NumberZero != null) {
            return _NumberZero!!
        }
        _NumberZero = ImageVector.Builder(
            name = "NumberZero",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.62f, 61.05f)
                curveToRelative(-13.76f, -21.62f, -34f, -33f, -58.62f, -33f)
                reflectiveCurveTo(83.14f, 39.43f, 69.38f, 61.05f)
                curveTo(58.17f, 78.66f, 52f, 102.44f, 52f, 128f)
                reflectiveCurveToRelative(6.17f, 49.33f, 17.38f, 66.94f)
                curveTo(83.14f, 216.57f, 103.41f, 228f, 128f, 228f)
                reflectiveCurveToRelative(44.86f, -11.43f, 58.62f, -33.06f)
                curveTo(197.83f, 177.33f, 204f, 153.56f, 204f, 128f)
                reflectiveCurveTo(197.83f, 78.66f, 186.62f, 61.05f)
                close()
                moveToRelative(-20.25f, 121f)
                curveTo(157.11f, 196.62f, 144.2f, 204f, 128f, 204f)
                reflectiveCurveToRelative(-29.11f, -7.38f, -38.37f, -21.94f)
                curveTo(80.84f, 168.25f, 76f, 149.05f, 76f, 128f)
                reflectiveCurveToRelative(4.84f, -40.25f, 13.63f, -54.06f)
                curveTo(98.89f, 59.38f, 111.8f, 52f, 128f, 52f)
                reflectiveCurveToRelative(29.11f, 7.38f, 38.37f, 21.94f)
                curveTo(175.16f, 87.75f, 180f, 107f, 180f, 128f)
                reflectiveCurveTo(175.16f, 168.25f, 166.37f, 182.06f)
                close()
            }
        }.build()
        return _NumberZero!!
    }

@Suppress("ObjectPropertyName")
private var _NumberZero: ImageVector? = null
