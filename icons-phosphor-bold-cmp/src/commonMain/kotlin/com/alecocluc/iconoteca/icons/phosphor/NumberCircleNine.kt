package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberCircleNine: ImageVector
    get() {
        if (_NumberCircleNine != null) {
            return _NumberCircleNine!!
        }
        _NumberCircleNine = ImageVector.Builder(
            name = "NumberCircleNine",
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
                moveTo(148f, 73.36f)
                arcToRelative(40f, 40f, 0f, true, false, -25.06f, 74.32f)
                lineTo(109.7f, 169.85f)
                arcToRelative(12f, 12f, 0f, true, false, 20.6f, 12.3f)
                lineTo(162.64f, 128f)
                arcTo(40f, 40f, 0f, false, false, 148f, 73.36f)
                close()
                moveTo(141.86f, 116f)
                lineToRelative(0f, 0f)
                arcTo(16f, 16f, 0f, true, true, 136f, 94.14f)
                arcTo(16f, 16f, 0f, false, true, 141.84f, 116f)
                close()
            }
        }.build()
        return _NumberCircleNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleNine: ImageVector? = null
