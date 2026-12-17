package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSix: ImageVector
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
                moveTo(128f, 106f)
                arcToRelative(53.74f, 53.74f, 0f, false, false, -19.94f, 3.83f)
                lineTo(141.23f, 51f)
                arcToRelative(6f, 6f, 0f, true, false, -10.46f, -5.89f)
                lineToRelative(-49.54f, 88f)
                arcTo(54f, 54f, 0f, true, false, 128f, 106f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(42f, 42f, 0f, true, true, 42f, -42f)
                arcTo(42f, 42f, 0f, false, true, 128f, 202f)
                close()
            }
        }.build()
        return _NumberSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSix: ImageVector? = null
