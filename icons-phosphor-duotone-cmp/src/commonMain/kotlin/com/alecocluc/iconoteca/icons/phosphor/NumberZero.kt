package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberZero: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(183.25f, 63.2f)
                curveTo(170.25f, 42.79f, 151.15f, 32f, 128f, 32f)
                reflectiveCurveTo(85.75f, 42.79f, 72.75f, 63.2f)
                curveTo(62f, 80.18f, 56f, 103.19f, 56f, 128f)
                reflectiveCurveToRelative(6f, 47.82f, 16.75f, 64.8f)
                curveToRelative(13f, 20.41f, 32.1f, 31.2f, 55.25f, 31.2f)
                reflectiveCurveToRelative(42.25f, -10.79f, 55.25f, -31.2f)
                curveToRelative(10.8f, -17f, 16.75f, -40f, 16.75f, -64.8f)
                reflectiveCurveTo(194.05f, 80.18f, 183.25f, 63.2f)
                close()
                moveTo(128f, 208f)
                curveToRelative(-38.68f, 0f, -56f, -40.18f, -56f, -80f)
                reflectiveCurveToRelative(17.32f, -80f, 56f, -80f)
                reflectiveCurveToRelative(56f, 40.18f, 56f, 80f)
                reflectiveCurveTo(166.68f, 208f, 128f, 208f)
                close()
            }
        }.build()
        return _NumberZero!!
    }

@Suppress("ObjectPropertyName")
private var _NumberZero: ImageVector? = null
