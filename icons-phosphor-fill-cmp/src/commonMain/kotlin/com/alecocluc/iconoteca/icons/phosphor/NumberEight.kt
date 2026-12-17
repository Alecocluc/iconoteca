package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NumberEight: ImageVector
    get() {
        if (_NumberEight != null) {
            return _NumberEight!!
        }
        _NumberEight = ImageVector.Builder(
            name = "NumberEight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 92f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 92f)
                close()
                moveToRelative(20f, 36f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 128f)
                close()
                moveToRelative(88f, -88f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 40f)
                close()
                moveTo(172f, 156f)
                arcToRelative(44f, 44f, 0f, false, false, -20.23f, -37f)
                arcToRelative(36f, 36f, 0f, true, false, -47.54f, 0f)
                arcTo(44f, 44f, 0f, true, false, 172f, 156f)
                close()
            }
        }.build()
        return _NumberEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberEight: ImageVector? = null
