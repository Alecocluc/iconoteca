package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberSeven: ImageVector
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
                moveTo(171.83f, 49.15f)
                lineToRelative(-48f, 160f)
                arcTo(4f, 4f, 0f, false, true, 120f, 212f)
                arcToRelative(3.82f, 3.82f, 0f, false, true, -1.15f, -0.17f)
                arcToRelative(4f, 4f, 0f, false, true, -2.68f, -5f)
                lineTo(162.62f, 52f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 3.83f, 5.15f)
                close()
            }
        }.build()
        return _NumberSeven!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSeven: ImageVector? = null
