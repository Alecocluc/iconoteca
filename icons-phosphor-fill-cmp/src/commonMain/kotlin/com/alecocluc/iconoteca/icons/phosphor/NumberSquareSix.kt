package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NumberSquareSix: ImageVector
    get() {
        if (_NumberSquareSix != null) {
            return _NumberSquareSix!!
        }
        _NumberSquareSix = ImageVector.Builder(
            name = "NumberSquareSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 148f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 148f, 148f)
                close()
                moveTo(224f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(164f, 148f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                curveToRelative(-0.61f, 0f, -1.22f, 0f, -1.82f, 0f)
                lineTo(142.87f, 84.1f)
                arcToRelative(8f, 8f, 0f, false, false, -13.74f, -8.2f)
                reflectiveCurveToRelative(-32.4f, 54.28f, -32.47f, 54.42f)
                arcTo(36f, 36f, 0f, true, false, 164f, 148f)
                close()
            }
        }.build()
        return _NumberSquareSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareSix: ImageVector? = null
