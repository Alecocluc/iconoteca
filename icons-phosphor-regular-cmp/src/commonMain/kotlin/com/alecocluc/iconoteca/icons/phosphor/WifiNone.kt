package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.WifiNone: ImageVector
    get() {
        if (_WifiNone != null) {
            return _WifiNone!!
        }
        _WifiNone = ImageVector.Builder(
            name = "WifiNone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 204f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 204f)
                close()
            }
        }.build()
        return _WifiNone!!
    }

@Suppress("ObjectPropertyName")
private var _WifiNone: ImageVector? = null
