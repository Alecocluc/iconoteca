package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSquareNine: ImageVector
    get() {
        if (_NumberSquareNine != null) {
            return _NumberSquareNine!!
        }
        _NumberSquareNine = ImageVector.Builder(
            name = "NumberSquareNine",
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
                moveToRelative(-96f, -61.36f)
                arcToRelative(39.81f, 39.81f, 0f, false, false, 14.94f, 5f)
                lineTo(109.7f, 169.85f)
                arcToRelative(12f, 12f, 0f, true, false, 20.6f, 12.3f)
                lineTo(162.64f, 128f)
                arcTo(40f, 40f, 0f, true, false, 108f, 142.64f)
                close()
                moveTo(114.14f, 100f)
                arcToRelative(16f, 16f, 0f, false, true, 27.72f, 16f)
                lineToRelative(0f, 0f)
                arcToRelative(16f, 16f, 0f, false, true, -27.7f, -16f)
                close()
            }
        }.build()
        return _NumberSquareNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareNine: ImageVector? = null
