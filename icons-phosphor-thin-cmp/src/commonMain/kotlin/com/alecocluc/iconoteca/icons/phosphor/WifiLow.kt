package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WifiLow: ImageVector
    get() {
        if (_WifiLow != null) {
            return _WifiLow!!
        }
        _WifiLow = ImageVector.Builder(
            name = "WifiLow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 204f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 204f)
                close()
                moveToRelative(34.35f, -42.23f)
                arcToRelative(72f, 72f, 0f, false, false, -84.7f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 4.71f, 6.46f)
                arcToRelative(64f, 64f, 0f, false, true, 75.28f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 4.71f, -6.46f)
                close()
            }
        }.build()
        return _WifiLow!!
    }

@Suppress("ObjectPropertyName")
private var _WifiLow: ImageVector? = null
