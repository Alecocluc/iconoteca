package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSeven: ImageVector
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
                moveTo(173.75f, 49.72f)
                lineToRelative(-48f, 160f)
                arcToRelative(6f, 6f, 0f, true, true, -11.5f, -3.45f)
                lineTo(159.94f, 54f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, true, 5.75f, 7.72f)
                close()
            }
        }.build()
        return _NumberSeven!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSeven: ImageVector? = null
