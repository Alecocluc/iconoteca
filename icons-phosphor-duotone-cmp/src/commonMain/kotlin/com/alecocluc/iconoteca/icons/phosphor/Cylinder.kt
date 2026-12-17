package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Cylinder: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 60f)
                curveToRelative(0f, 19.88f, -28.65f, 36f, -64f, 36f)
                reflectiveCurveTo(64f, 79.88f, 64f, 60f)
                reflectiveCurveToRelative(28.65f, -36f, 64f, -36f)
                reflectiveCurveTo(192f, 40.12f, 192f, 60f)
                close()
            }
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
                moveToRelative(0f, 16f)
                curveToRelative(26.49f, 0f, 56f, 11.5f, 56f, 28f)
                reflectiveCurveToRelative(-29.51f, 28f, -56f, 28f)
                reflectiveCurveTo(72f, 76.5f, 72f, 60f)
                reflectiveCurveTo(101.51f, 32f, 128f, 32f)
                close()
                moveToRelative(0f, 192f)
                curveToRelative(-29.83f, 0f, -56f, -13.08f, -56f, -28f)
                verticalLineTo(88f)
                curveToRelative(13.1f, 9.85f, 33.14f, 16f, 56f, 16f)
                reflectiveCurveToRelative(42.9f, -6.2f, 56f, -16f)
                verticalLineTo(196f)
                curveTo(184f, 210.92f, 157.83f, 224f, 128f, 224f)
                close()
            }
        }.build()
        return _Cylinder!!
    }

@Suppress("ObjectPropertyName")
private var _Cylinder: ImageVector? = null
