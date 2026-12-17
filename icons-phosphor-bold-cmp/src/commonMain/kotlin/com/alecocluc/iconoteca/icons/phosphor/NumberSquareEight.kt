package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSquareEight: ImageVector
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
                moveTo(88f, 152f)
                arcToRelative(40f, 40f, 0f, true, false, 67.6f, -28.91f)
                arcToRelative(36f, 36f, 0f, true, false, -55.2f, 0f)
                arcTo(39.87f, 39.87f, 0f, false, false, 88f, 152f)
                close()
                moveToRelative(40f, 16f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 168f)
                close()
                moveToRelative(-12f, -68f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 100f)
                close()
            }
        }.build()
        return _NumberSquareEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareEight: ImageVector? = null
