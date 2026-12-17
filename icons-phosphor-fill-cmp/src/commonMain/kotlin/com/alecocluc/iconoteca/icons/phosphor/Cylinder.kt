package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Cylinder: ImageVector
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
                moveTo(128f, 16f)
                curveTo(87.63f, 16f, 56f, 35.33f, 56f, 60f)
                verticalLineTo(196f)
                curveToRelative(0f, 24.67f, 31.63f, 44f, 72f, 44f)
                reflectiveCurveToRelative(72f, -19.33f, 72f, -44f)
                verticalLineTo(60f)
                curveTo(200f, 35.33f, 168.37f, 16f, 128f, 16f)
                close()
                moveToRelative(0f, 208f)
                curveToRelative(-29.83f, 0f, -56f, -13.08f, -56f, -28f)
                verticalLineTo(77.43f)
                curveTo(82.92f, 88.5f, 103.9f, 96f, 128f, 96f)
                reflectiveCurveToRelative(45.08f, -7.5f, 56f, -18.57f)
                verticalLineTo(196f)
                curveTo(184f, 210.92f, 157.83f, 224f, 128f, 224f)
                close()
            }
        }.build()
        return _Cylinder!!
    }

@Suppress("ObjectPropertyName")
private var _Cylinder: ImageVector? = null
