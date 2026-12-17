package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BracketsRound: ImageVector
    get() {
        if (_BracketsRound != null) {
            return _BracketsRound!!
        }
        _BracketsRound = ImageVector.Builder(
            name = "BracketsRound",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                curveToRelative(0f, 64f, -40f, 88f, -40f, 88f)
                horizontalLineTo(72f)
                reflectiveCurveToRelative(-40f, -24f, -40f, -88f)
                reflectiveCurveTo(72f, 40f, 72f, 40f)
                horizontalLineTo(184f)
                reflectiveCurveTo(224f, 64f, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 128f)
                curveToRelative(0f, 58.29f, 34.67f, 80.25f, 36.15f, 81.16f)
                arcToRelative(8f, 8f, 0f, false, true, -8.27f, 13.7f)
                curveTo(66.09f, 221.78f, 24f, 195.75f, 24f, 128f)
                reflectiveCurveTo(66.09f, 34.22f, 67.88f, 33.14f)
                arcToRelative(8f, 8f, 0f, false, true, 8.26f, 13.7f)
                curveTo(74.54f, 47.83f, 40f, 69.82f, 40f, 128f)
                close()
                moveTo(188.12f, 33.14f)
                arcToRelative(8f, 8f, 0f, false, false, -8.27f, 13.7f)
                curveTo(181.33f, 47.75f, 216f, 69.71f, 216f, 128f)
                reflectiveCurveToRelative(-34.67f, 80.25f, -36.12f, 81.14f)
                arcToRelative(8f, 8f, 0f, false, false, 8.24f, 13.72f)
                curveTo(189.91f, 221.78f, 232f, 195.75f, 232f, 128f)
                reflectiveCurveTo(189.91f, 34.22f, 188.12f, 33.14f)
                close()
            }
        }.build()
        return _BracketsRound!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsRound: ImageVector? = null
