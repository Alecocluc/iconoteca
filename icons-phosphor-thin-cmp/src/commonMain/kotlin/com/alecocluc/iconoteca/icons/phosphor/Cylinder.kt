package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Cylinder: ImageVector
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
                moveTo(128f, 20f)
                curveTo(89.87f, 20f, 60f, 37.57f, 60f, 60f)
                verticalLineTo(196f)
                curveToRelative(0f, 22.43f, 29.87f, 40f, 68f, 40f)
                reflectiveCurveToRelative(68f, -17.57f, 68f, -40f)
                verticalLineTo(60f)
                curveTo(196f, 37.57f, 166.13f, 20f, 128f, 20f)
                close()
                moveToRelative(0f, 8f)
                curveToRelative(32.52f, 0f, 60f, 14.65f, 60f, 32f)
                reflectiveCurveToRelative(-27.48f, 32f, -60f, 32f)
                reflectiveCurveTo(68f, 77.35f, 68f, 60f)
                reflectiveCurveTo(95.48f, 28f, 128f, 28f)
                close()
                moveToRelative(60f, 168f)
                curveToRelative(0f, 17.35f, -27.48f, 32f, -60f, 32f)
                reflectiveCurveToRelative(-60f, -14.65f, -60f, -32f)
                verticalLineTo(79.11f)
                curveTo(79.35f, 91.65f, 101.71f, 100f, 128f, 100f)
                reflectiveCurveToRelative(48.65f, -8.35f, 60f, -20.89f)
                close()
            }
        }.build()
        return _Cylinder!!
    }

@Suppress("ObjectPropertyName")
private var _Cylinder: ImageVector? = null
