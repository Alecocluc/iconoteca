package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberSix: ImageVector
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
                moveTo(128f, 108f)
                arcToRelative(51.66f, 51.66f, 0f, false, false, -24.74f, 6.27f)
                lineTo(139.49f, 50f)
                arcToRelative(4f, 4f, 0f, false, false, -7f, -3.92f)
                lineTo(83f, 134.05f)
                arcTo(52f, 52f, 0f, true, false, 128f, 108f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 128f, 204f)
                close()
            }
        }.build()
        return _NumberSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSix: ImageVector? = null
