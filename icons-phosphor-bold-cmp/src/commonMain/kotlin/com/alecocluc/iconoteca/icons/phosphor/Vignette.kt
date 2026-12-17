package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Vignette: ImageVector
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
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 160f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
                moveTo(81.43f, 166.05f)
                curveTo(94f, 175.05f, 110.56f, 180f, 128f, 180f)
                reflectiveCurveToRelative(34f, -4.95f, 46.57f, -13.95f)
                curveTo(188.19f, 156.32f, 196f, 142.45f, 196f, 128f)
                reflectiveCurveToRelative(-7.81f, -28.32f, -21.43f, -38f)
                curveTo(162f, 81f, 145.44f, 76f, 128f, 76f)
                reflectiveCurveTo(94f, 81f, 81.43f, 90f)
                curveTo(67.81f, 99.68f, 60f, 113.55f, 60f, 128f)
                reflectiveCurveTo(67.81f, 156.32f, 81.43f, 166.05f)
                close()
                moveTo(128f, 100f)
                curveToRelative(23.85f, 0f, 44f, 12.82f, 44f, 28f)
                reflectiveCurveToRelative(-20.15f, 28f, -44f, 28f)
                reflectiveCurveToRelative(-44f, -12.82f, -44f, -28f)
                reflectiveCurveTo(104.15f, 100f, 128f, 100f)
                close()
            }
        }.build()
        return _Vignette!!
    }

@Suppress("ObjectPropertyName")
private var _Vignette: ImageVector? = null
