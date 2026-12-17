package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSquareZero: ImageVector
    get() {
        if (_NumberSquareZero != null) {
            return _NumberSquareZero!!
        }
        _NumberSquareZero = ImageVector.Builder(
            name = "NumberSquareZero",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 188f)
                curveToRelative(28.26f, 0f, 48f, -24.67f, 48f, -60f)
                reflectiveCurveToRelative(-19.74f, -60f, -48f, -60f)
                reflectiveCurveTo(80f, 92.67f, 80f, 128f)
                reflectiveCurveTo(99.74f, 188f, 128f, 188f)
                close()
                moveToRelative(0f, -96f)
                curveToRelative(23.33f, 0f, 24f, 32.32f, 24f, 36f)
                reflectiveCurveToRelative(-0.67f, 36f, -24f, 36f)
                reflectiveCurveToRelative(-24f, -32.32f, -24f, -36f)
                reflectiveCurveTo(104.67f, 92f, 128f, 92f)
                close()
                moveToRelative(80f, -64f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _NumberSquareZero!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareZero: ImageVector? = null
