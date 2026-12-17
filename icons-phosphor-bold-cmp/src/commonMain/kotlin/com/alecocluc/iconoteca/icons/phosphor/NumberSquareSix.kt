package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSquareSix: ImageVector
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
                moveTo(208f, 28f)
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
                moveToRelative(-76f, -16f)
                arcToRelative(40f, 40f, 0f, false, false, 5.06f, -79.67f)
                lineTo(146.3f, 86.15f)
                arcToRelative(12f, 12f, 0f, true, false, -20.6f, -12.3f)
                lineToRelative(-32.24f, 54f)
                arcTo(40f, 40f, 0f, false, false, 128f, 188f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 132f)
                close()
            }
        }.build()
        return _NumberSquareSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareSix: ImageVector? = null
