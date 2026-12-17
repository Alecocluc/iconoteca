package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSeven: ImageVector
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
                moveTo(179.49f, 51.45f)
                lineToRelative(-48f, 160f)
                arcTo(12f, 12f, 0f, false, true, 120f, 220f)
                arcToRelative(11.82f, 11.82f, 0f, false, true, -3.45f, -0.51f)
                arcToRelative(12f, 12f, 0f, false, true, -8f, -14.94f)
                lineTo(151.87f, 60f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, 11.49f, 15.45f)
                close()
            }
        }.build()
        return _NumberSeven!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSeven: ImageVector? = null
