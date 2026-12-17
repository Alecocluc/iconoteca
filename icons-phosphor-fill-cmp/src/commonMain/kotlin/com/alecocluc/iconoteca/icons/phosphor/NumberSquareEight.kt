package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NumberSquareEight: ImageVector
    get() {
        if (_NumberSquareEight != null) {
            return _NumberSquareEight!!
        }
        _NumberSquareEight = ImageVector.Builder(
            name = "NumberSquareEight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 100f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 100f)
                close()
                moveToRelative(16f, 32f)
                arcToRelative(20f, 20f, 0f, true, false, 20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 128f, 132f)
                close()
                moveToRelative(96f, -84f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(164f, 152f)
                arcToRelative(35.93f, 35.93f, 0f, false, false, -14.19f, -28.61f)
                arcToRelative(32f, 32f, 0f, true, false, -43.62f, 0f)
                arcTo(36f, 36f, 0f, true, false, 164f, 152f)
                close()
            }
        }.build()
        return _NumberSquareEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareEight: ImageVector? = null
