package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Cylinder: ImageVector
    get() {
        if (_Cylinder != null) {
            return _Cylinder!!
        }
        _Cylinder = ImageVector.Builder(
            name = "Cylinder",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 18f)
                curveTo(88.75f, 18f, 58f, 36.45f, 58f, 60f)
                verticalLineTo(196f)
                curveToRelative(0f, 23.55f, 30.75f, 42f, 70f, 42f)
                reflectiveCurveToRelative(70f, -18.45f, 70f, -42f)
                verticalLineTo(60f)
                curveTo(198f, 36.45f, 167.25f, 18f, 128f, 18f)
                close()
                moveToRelative(0f, 12f)
                curveToRelative(31.44f, 0f, 58f, 13.74f, 58f, 30f)
                reflectiveCurveToRelative(-26.56f, 30f, -58f, 30f)
                reflectiveCurveTo(70f, 76.26f, 70f, 60f)
                reflectiveCurveTo(96.56f, 30f, 128f, 30f)
                close()
                moveToRelative(0f, 196f)
                curveToRelative(-31.44f, 0f, -58f, -13.74f, -58f, -30f)
                verticalLineTo(83.81f)
                curveTo(82.48f, 94.87f, 103.59f, 102f, 128f, 102f)
                reflectiveCurveToRelative(45.52f, -7.13f, 58f, -18.19f)
                verticalLineTo(196f)
                curveTo(186f, 212.26f, 159.44f, 226f, 128f, 226f)
                close()
            }
        }.build()
        return _Cylinder!!
    }

@Suppress("ObjectPropertyName")
private var _Cylinder: ImageVector? = null
