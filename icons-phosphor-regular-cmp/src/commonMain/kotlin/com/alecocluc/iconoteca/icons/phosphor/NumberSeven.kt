package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.NumberSeven: ImageVector
    get() {
        if (_NumberSeven != null) {
            return _NumberSeven!!
        }
        _NumberSeven = ImageVector.Builder(
            name = "NumberSeven",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(175.66f, 50.3f)
                lineToRelative(-48f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -15.32f, -4.6f)
                lineTo(157.25f, 56f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 7.66f, 10.3f)
                close()
            }
        }.build()
        return _NumberSeven!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSeven: ImageVector? = null
