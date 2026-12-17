package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleSix: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(0f, -104f)
                arcToRelative(32.08f, 32.08f, 0f, false, false, -9.75f, 1.52f)
                lineToRelative(21.18f, -35.47f)
                arcToRelative(4f, 4f, 0f, false, false, -6.86f, -4.1f)
                lineToRelative(-32.24f, 54f)
                arcTo(32f, 32f, 0f, true, false, 128f, 116f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 172f)
                close()
            }
        }.build()
        return _NumberCircleSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleSix: ImageVector? = null
