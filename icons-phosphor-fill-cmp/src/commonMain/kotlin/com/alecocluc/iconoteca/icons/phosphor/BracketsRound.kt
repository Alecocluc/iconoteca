package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BracketsRound: ImageVector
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
                moveTo(99.61f, 176.86f)
                arcToRelative(8f, 8f, 0f, false, true, -7.19f, 14.3f)
                arcTo(71.23f, 71.23f, 0f, false, true, 56f, 128f)
                arcTo(71.23f, 71.23f, 0f, false, true, 92.42f, 64.84f)
                arcToRelative(8f, 8f, 0f, false, true, 7.18f, 14.3f)
                curveTo(98.37f, 79.78f, 72f, 93.76f, 72f, 128f)
                reflectiveCurveTo(98.48f, 176.28f, 99.61f, 176.86f)
                close()
                moveToRelative(64f, 14.3f)
                arcToRelative(8f, 8f, 0f, true, true, -7.16f, -14.32f)
                curveToRelative(1.1f, -0.56f, 27.58f, -14.52f, 27.58f, -48.84f)
                reflectiveCurveToRelative(-26.48f, -48.28f, -27.61f, -48.86f)
                arcToRelative(8f, 8f, 0f, false, true, 7.19f, -14.3f)
                arcTo(71.23f, 71.23f, 0f, false, true, 200f, 128f)
                arcTo(71.23f, 71.23f, 0f, false, true, 163.58f, 191.16f)
                close()
            }
        }.build()
        return _BracketsRound!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsRound: ImageVector? = null
