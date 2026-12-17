package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberZero: ImageVector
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
                moveTo(179.87f, 65.35f)
                curveTo(167.65f, 46.15f, 149.71f, 36f, 128f, 36f)
                reflectiveCurveTo(88.35f, 46.15f, 76.13f, 65.35f)
                curveTo(65.73f, 81.69f, 60f, 103.94f, 60f, 128f)
                reflectiveCurveToRelative(5.73f, 46.31f, 16.13f, 62.65f)
                curveTo(88.35f, 209.85f, 106.29f, 220f, 128f, 220f)
                reflectiveCurveToRelative(39.65f, -10.15f, 51.87f, -29.35f)
                curveTo(190.27f, 174.31f, 196f, 152.06f, 196f, 128f)
                reflectiveCurveTo(190.27f, 81.69f, 179.87f, 65.35f)
                close()
                moveTo(128f, 212f)
                curveToRelative(-41.45f, 0f, -60f, -42.19f, -60f, -84f)
                reflectiveCurveToRelative(18.55f, -84f, 60f, -84f)
                reflectiveCurveToRelative(60f, 42.19f, 60f, 84f)
                reflectiveCurveTo(169.45f, 212f, 128f, 212f)
                close()
            }
        }.build()
        return _NumberZero!!
    }

@Suppress("ObjectPropertyName")
private var _NumberZero: ImageVector? = null
