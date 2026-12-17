package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NumberNine: ImageVector
    get() {
        if (_NumberNine != null) {
            return _NumberNine!!
        }
        _NumberNine = ImageVector.Builder(
            name = "NumberNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveTo(166.3f, 129.62f)
                lineTo(132.62f, 188f)
                arcToRelative(8f, 8f, 0f, false, true, -13.86f, -8f)
                lineToRelative(16.52f, -28.61f)
                arcTo(44.79f, 44.79f, 0f, false, true, 128f, 152f)
                arcToRelative(44.05f, 44.05f, 0f, true, true, 38.3f, -22.38f)
                close()
                moveTo(156f, 108f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 156f, 108f)
                close()
            }
        }.build()
        return _NumberNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberNine: ImageVector? = null
