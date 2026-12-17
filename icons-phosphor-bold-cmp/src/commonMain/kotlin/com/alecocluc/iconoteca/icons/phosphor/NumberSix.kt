package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSix: ImageVector
    get() {
        if (_NumberSix != null) {
            return _NumberSix!!
        }
        _NumberSix = ImageVector.Builder(
            name = "NumberSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 100f)
                arcToRelative(59.21f, 59.21f, 0f, false, false, -7.81f, 0.53f)
                lineToRelative(26.27f, -46.64f)
                arcToRelative(12f, 12f, 0f, false, false, -20.92f, -11.78f)
                lineTo(76f, 130.13f)
                arcTo(60f, 60f, 0f, true, false, 128f, 100f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 196f)
                close()
            }
        }.build()
        return _NumberSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSix: ImageVector? = null
