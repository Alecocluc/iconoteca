package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Vignette: ImageVector
    get() {
        if (_Vignette != null) {
            return _Vignette!!
        }
        _Vignette = ImageVector.Builder(
            name = "Vignette",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
                moveTo(128f, 176f)
                curveToRelative(-35.35f, 0f, -64f, -21.49f, -64f, -48f)
                reflectiveCurveToRelative(28.65f, -48f, 64f, -48f)
                reflectiveCurveToRelative(64f, 21.49f, 64f, 48f)
                reflectiveCurveTo(163.35f, 176f, 128f, 176f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 160f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                verticalLineTo(200f)
                close()
                moveTo(178.05f, 87.66f)
                curveTo(164.59f, 77.56f, 146.81f, 72f, 128f, 72f)
                reflectiveCurveTo(91.41f, 77.56f, 78f, 87.66f)
                curveTo(63.79f, 98.27f, 56f, 112.6f, 56f, 128f)
                reflectiveCurveToRelative(7.79f, 29.73f, 22f, 40.34f)
                curveTo(91.41f, 178.44f, 109.19f, 184f, 128f, 184f)
                reflectiveCurveToRelative(36.59f, -5.56f, 50.05f, -15.66f)
                curveTo(192.21f, 157.73f, 200f, 143.4f, 200f, 128f)
                reflectiveCurveTo(192.21f, 98.27f, 178.05f, 87.66f)
                close()
                moveTo(128f, 168f)
                curveToRelative(-30.88f, 0f, -56f, -17.94f, -56f, -40f)
                reflectiveCurveToRelative(25.12f, -40f, 56f, -40f)
                reflectiveCurveToRelative(56f, 17.94f, 56f, 40f)
                reflectiveCurveTo(158.88f, 168f, 128f, 168f)
                close()
            }
        }.build()
        return _Vignette!!
    }

@Suppress("ObjectPropertyName")
private var _Vignette: ImageVector? = null
