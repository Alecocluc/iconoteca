package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Vignette: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(4f, 156f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(128f, 76f)
                curveToRelative(-37.5f, 0f, -68f, 23.33f, -68f, 52f)
                reflectiveCurveToRelative(30.5f, 52f, 68f, 52f)
                reflectiveCurveToRelative(68f, -23.33f, 68f, -52f)
                reflectiveCurveTo(165.5f, 76f, 128f, 76f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-33.08f, 0f, -60f, -19.74f, -60f, -44f)
                reflectiveCurveToRelative(26.92f, -44f, 60f, -44f)
                reflectiveCurveToRelative(60f, 19.74f, 60f, 44f)
                reflectiveCurveTo(161.08f, 172f, 128f, 172f)
                close()
            }
        }.build()
        return _Vignette!!
    }

@Suppress("ObjectPropertyName")
private var _Vignette: ImageVector? = null
