package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WifiLow: ImageVector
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
                moveTo(138f, 204f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 204f)
                close()
                moveToRelative(33.53f, -43.85f)
                arcToRelative(74f, 74f, 0f, false, false, -87.06f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 7.06f, 9.7f)
                arcToRelative(62f, 62f, 0f, false, true, 72.94f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 8.38f, -1.32f)
                arcTo(6f, 6f, 0f, false, false, 171.53f, 160.15f)
                close()
            }
        }.build()
        return _WifiLow!!
    }

@Suppress("ObjectPropertyName")
private var _WifiLow: ImageVector? = null
