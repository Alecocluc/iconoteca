package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.WifiHigh: ImageVector
    get() {
        if (_WifiHigh != null) {
            return _WifiHigh!!
        }
        _WifiHigh = ImageVector.Builder(
            name = "WifiHigh",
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
                moveTo(237.08f, 87f)
                arcTo(172f, 172f, 0f, false, false, 18.92f, 87f)
                arcTo(8f, 8f, 0f, false, false, 29.08f, 99.37f)
                arcToRelative(156f, 156f, 0f, false, true, 197.84f, 0f)
                arcTo(8f, 8f, 0f, false, false, 237.08f, 87f)
                close()
                moveTo(205f, 122.77f)
                arcToRelative(124f, 124f, 0f, false, false, -153.94f, 0f)
                arcTo(8f, 8f, 0f, false, false, 61f, 135.31f)
                arcToRelative(108f, 108f, 0f, false, true, 134.06f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 11.24f, -1.3f)
                arcTo(8f, 8f, 0f, false, false, 205f, 122.77f)
                close()
                moveToRelative(-32.26f, 35.76f)
                arcToRelative(76.05f, 76.05f, 0f, false, false, -89.42f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 9.42f, 12.94f)
                arcToRelative(60f, 60f, 0f, false, true, 70.58f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 9.42f, -12.94f)
                close()
            }
        }.build()
        return _WifiHigh!!
    }

@Suppress("ObjectPropertyName")
private var _WifiHigh: ImageVector? = null
