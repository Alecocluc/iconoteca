package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Cylinder: ImageVector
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
                moveTo(179.14f, 24.08f)
                curveTo(165.28f, 16.29f, 147.12f, 12f, 128f, 12f)
                reflectiveCurveTo(90.72f, 16.29f, 76.86f, 24.08f)
                curveTo(60.83f, 33.1f, 52f, 45.86f, 52f, 60f)
                verticalLineTo(196f)
                curveToRelative(0f, 14.14f, 8.83f, 26.9f, 24.86f, 35.92f)
                curveTo(90.72f, 239.71f, 108.88f, 244f, 128f, 244f)
                reflectiveCurveToRelative(37.28f, -4.29f, 51.14f, -12.08f)
                curveToRelative(16f, -9f, 24.86f, -21.78f, 24.86f, -35.92f)
                verticalLineTo(60f)
                curveTo(204f, 45.86f, 195.17f, 33.1f, 179.14f, 24.08f)
                close()
                moveTo(88.63f, 45f)
                curveToRelative(10.17f, -5.72f, 24.52f, -9f, 39.37f, -9f)
                reflectiveCurveToRelative(29.2f, 3.28f, 39.37f, 9f)
                curveToRelative(8f, 4.52f, 12.63f, 10f, 12.63f, 15f)
                reflectiveCurveToRelative(-4.6f, 10.48f, -12.63f, 15f)
                curveToRelative(-10.17f, 5.72f, -24.52f, 9f, -39.37f, 9f)
                reflectiveCurveToRelative(-29.2f, -3.28f, -39.37f, -9f)
                curveTo(80.6f, 70.48f, 76f, 65f, 76f, 60f)
                reflectiveCurveTo(80.6f, 49.52f, 88.63f, 45f)
                close()
                moveToRelative(78.74f, 166f)
                curveToRelative(-10.17f, 5.72f, -24.52f, 9f, -39.37f, 9f)
                reflectiveCurveToRelative(-29.2f, -3.28f, -39.37f, -9f)
                curveTo(80.6f, 206.48f, 76f, 201f, 76f, 196f)
                verticalLineTo(95.4f)
                lineToRelative(0.86f, 0.52f)
                curveTo(90.72f, 103.71f, 108.88f, 108f, 128f, 108f)
                reflectiveCurveToRelative(37.28f, -4.29f, 51.14f, -12.08f)
                lineToRelative(0.86f, -0.52f)
                verticalLineTo(196f)
                curveTo(180f, 201f, 175.4f, 206.48f, 167.37f, 211f)
                close()
            }
        }.build()
        return _Cylinder!!
    }

@Suppress("ObjectPropertyName")
private var _Cylinder: ImageVector? = null
