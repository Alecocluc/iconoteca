package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberCircleSix: ImageVector
    get() {
        if (_NumberCircleSix != null) {
            return _NumberCircleSix!!
        }
        _NumberCircleSix = ImageVector.Builder(
            name = "NumberCircleSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(5.06f, -103.67f)
                lineTo(146.3f, 86.15f)
                arcToRelative(12f, 12f, 0f, true, false, -20.6f, -12.3f)
                lineToRelative(-32.24f, 54f)
                arcToRelative(40f, 40f, 0f, true, false, 39.6f, -19.53f)
                close()
                moveTo(128f, 164f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _NumberCircleSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleSix: ImageVector? = null
