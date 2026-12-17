package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleEight: ImageVector
    get() {
        if (_NumberCircleEight != null) {
            return _NumberCircleEight!!
        }
        _NumberCircleEight = ImageVector.Builder(
            name = "NumberCircleEight",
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
                moveToRelative(14.9f, -96.31f)
                arcToRelative(28f, 28f, 0f, true, false, -29.8f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 29.8f, 0f)
                close()
                moveTo(108f, 100f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 100f)
                close()
                moveToRelative(20f, 76f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 176f)
                close()
            }
        }.build()
        return _NumberCircleEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleEight: ImageVector? = null
